plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.compose)
}

// Release signing comes from outside the repository — ~/.gradle/gradle.properties
// or the environment — and never from a committed file. Without it a release
// build is produced unsigned, ready to be signed. Every update must be signed
// with the same key, or Android refuses to install it over the old one.
fun secret(property: String, variable: String): String? =
    providers.gradleProperty(property).orElse(providers.environmentVariable(variable)).orNull

val releaseStore = secret("lclReleaseStoreFile", "LCL_RELEASE_STORE_FILE")

// The update signing keys the app trusts: update/trusted_keys.txt, the same
// list the PC updater is built with. Only public keys are there. Update System
// V1 has exactly one production key: none means updates are not configured,
// and a list with more than one is refused here, in every build.
fun keyList(text: String) =
    text.lines().map { it.trim() }.filter { it.isNotEmpty() && !it.startsWith("#") }

fun keyLines(text: String) = keyList(text).joinToString("\\n")

val productionUpdateKeys = keyList(rootProject.file("../update/trusted_keys.txt").readText())

check(productionUpdateKeys.size <= 1) {
    "update/trusted_keys.txt lists ${productionUpdateKeys.size} production update keys; Update System V1 has exactly one"
}

val trustedUpdateKeys = productionUpdateKeys.joinToString("\\n")
// A debug build may name a local test release server and test keys, for the
// end-to-end update test; a release build never has either.
val updateTestEndpoint = providers.gradleProperty("lclUpdateTestEndpoint").orNull ?: ""
val updateTestKeys =
    providers.gradleProperty("lclUpdateTestKeys").orNull?.let { keyLines(file(it).readText()) }
        ?: ""

val manualAssets: File = layout.buildDirectory.dir("generated/manual-assets").get().asFile
val syncManual by
    tasks.registering(Sync::class) {
        from(rootProject.file("../users_manual")) {
            include("*.md", "MANIFEST.json", "examples/**", "solutions/**")
        }
        from(rootProject.file("../workflow")) {
            include("*.lcl")
            into("workflow")
        }
        from(layout.projectDirectory.dir("templates")) {
            include("*.lcl")
            into("templates")
        }
        from(rootProject.file("../impl/crates/lcl-protocol/catalog/topics.json"))
        from(rootProject.file("../impl/crates/lcl-workspace/assets/manual")) {
            include("manual.html", "manual.js", "manual.css")
        }
        into(manualAssets.resolve("manual"))
    }

/**
 * Android's versionCode for a product version: MAJOR * 1 000 000 + MINOR * 1 000 + PATCH (0.9.0 is
 * 9000), so it grows with the version. The version must be exactly MAJOR.MINOR.PATCH, MINOR and
 * PATCH at most 999 (0.5.999 is 5999 and 0.6.0 is 6000: no two versions share a code), and the code
 * within Android's range (at most 2 100 000 000). The release builder applies the same rule.
 */
fun versionCodeOf(version: String): Int {
    val m =
        Regex("^(\\d+)\\.(\\d+)\\.(\\d+)$").matchEntire(version)
            ?: error(
                "versionName $version is not exactly MAJOR.MINOR.PATCH, so no versionCode follows from it"
            )
    val (major, minor, patch) = m.destructured.toList().map { it.toLong() }
    require(minor <= 999 && patch <= 999) {
        "versionName $version: MINOR and PATCH must be at most 999 for a versionCode to follow"
    }
    val code = major * 1_000_000 + minor * 1_000 + patch
    require(code in 1..2_100_000_000) {
        "versionName $version gives versionCode $code, outside Android's range"
    }
    return code.toInt()
}

val productVersion = providers.fileContents(rootProject.layout.projectDirectory.file("../impl/Cargo.toml"))
    .asText.map { manifest ->
        val workspace = manifest.substringAfter("[workspace.package]", "").substringBefore("\n[")
        val version = Regex("(?m)^version\\s*=\\s*\"([^\"]+)\"").find(workspace)
        requireNotNull(version) { "impl/Cargo.toml has no workspace package version" }.groupValues[1]
    }

android {
    namespace = "io.lcl.workspace"
    compileSdk = 37

    defaultConfig {
        applicationId = "io.lcl.workspace"
        minSdk = 29
        targetSdk = 36
        // versionName is the product version exactly as impl/Cargo.toml has
        // it, which people see as ProductVersion.shown gives it (0.5.0 as
        // "0.5"). versionCode is Android's own number: it installs an update
        // only over a lower one, and it is never shown. Nobody types it: it
        // is derived from the version (MAJOR * 1 000 000 + MINOR * 1 000 +
        // PATCH, so 0.9.0 is 9000), which grows whenever the version does.
        // The properties let a build (or the update test in tools/e2e.sh)
        // set both without editing this file.
        versionName = providers.gradleProperty("lclVersionName").orElse(productVersion).get()
        versionCode =
            providers.gradleProperty("lclVersionCode").orNull?.toInt()
                ?: versionCodeOf(versionName!!)
        buildConfigField("String", "UPDATE_TRUSTED_KEYS", "\"$trustedUpdateKeys\"")
        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    signingConfigs {
        if (releaseStore != null) {
            create("release") {
                storeFile = file(releaseStore)
                storePassword = secret("lclReleaseStorePassword", "LCL_RELEASE_STORE_PASSWORD")
                keyAlias = secret("lclReleaseKeyAlias", "LCL_RELEASE_KEY_ALIAS")
                keyPassword = secret("lclReleaseKeyPassword", "LCL_RELEASE_KEY_PASSWORD")
            }
        }
    }

    buildTypes {
        debug {
            buildConfigField("String", "UPDATE_TEST_ENDPOINT", "\"$updateTestEndpoint\"")
            buildConfigField("String", "UPDATE_TEST_KEYS", "\"$updateTestKeys\"")
        }
        release {
            buildConfigField("String", "UPDATE_TEST_ENDPOINT", "\"\"")
            buildConfigField("String", "UPDATE_TEST_KEYS", "\"\"")
            isMinifyEnabled = false
            if (releaseStore != null) signingConfig = signingConfigs.getByName("release")
        }
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }

    buildFeatures {
        compose = true
        buildConfig = true
    }

    packaging {
        resources.excludes += "/META-INF/{AL2.0,LGPL2.1}"
    }

    testOptions {
        unitTests.isReturnDefaultValues = true
    }

    lint {
        abortOnError = true
        checkDependencies = false
    }

    // The Users Manual snapshot and the viewer the desktop workspace serves,
    // copied from the repository at build time: one source for both.
    sourceSets.getByName("main").assets.srcDir(manualAssets)
}

tasks.named("preBuild") { dependsOn(syncManual) }

tasks.withType<Test>().configureEach {
    dependsOn(syncManual)
    systemProperty("lcl.manualAssets", manualAssets.resolve("manual").path)
}

dependencies {
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.lifecycle.runtime.compose)
    implementation(libs.androidx.lifecycle.viewmodel.compose)
    implementation(platform(libs.compose.bom))
    implementation(libs.compose.ui)
    implementation(libs.compose.foundation)
    implementation(libs.compose.material3)
    implementation(libs.compose.ui.tooling.preview)
    implementation(libs.kotlinx.coroutines.android)
    implementation(libs.kotlinx.serialization.json)
    implementation(libs.zxing.core)
    implementation(libs.zxing.embedded)

    testImplementation(libs.junit)
    testImplementation(libs.kotlinx.coroutines.test)

    androidTestImplementation(platform(libs.compose.bom))
    androidTestImplementation(libs.androidx.test.ext.junit)
    androidTestImplementation(libs.androidx.test.runner)
    androidTestImplementation(libs.androidx.test.core)
    androidTestImplementation(libs.compose.ui.test.junit4)
    androidTestImplementation(libs.kotlinx.coroutines.test)
    debugImplementation(libs.compose.ui.test.manifest)
}
