package io.lcl.workspace.manual

import io.lcl.workspace.workspace.LclNames

/** Source paths within the packaged manual. The starter selection runs without seed data files. */
object BundledSamples {
    data class Group(val name: String, val paths: List<String>)

    val templates =
        Group(
            "Templates",
            listOf(
                    "description",
                    "context",
                    "definitions",
                    "rules",
                    "contracts",
                    "bindings",
                    "usage",
                    "stop_conditions",
                    "task",
                    "checks",
                    "data",
                    "output",
                )
                .map { "templates/$it.lcl" },
        )
    val rules =
        Group(
            "Workflow rules",
            listOf(
                    "rule_selection",
                    "security",
                    "ai_process",
                    "fixes",
                    "testing",
                    "readability",
                    "release",
                    "community",
                )
                .map { "workflow/$it.lcl" },
        )
    val examples =
        Group(
            "Examples",
            listOf(
                "examples/01/double.lcl",
                "examples/02/hello.lcl",
                "examples/05/equality.lcl",
                "examples/06/expressions.lcl",
                "examples/08/shop.lcl",
                "examples/09/test_double.lcl",
                "examples/10/squares.lcl",
            ),
        )
    val groups = listOf(rules, templates, examples)

    fun label(path: String): String =
        path.substringAfterLast('/').removeSuffix(".lcl").replace('_', ' ').replaceFirstChar {
            it.uppercase()
        }

    fun pages(
        children: (String) -> List<String>,
        read: (String) -> String,
    ): List<Pair<String, String>> {
        fun documents(folder: String): List<String> =
            children(folder).sorted().flatMap { name ->
                val path = "$folder/$name"
                when {
                    LclNames.isDocument(name) -> listOf(path)
                    '.' !in name -> documents(path)
                    else -> emptyList()
                }
            }

        fun index(title: String, paths: List<String>) = buildString {
            appendLine("# $title")
            appendLine()
            paths.forEach { path -> appendLine("- [${path.substringAfter('/')}]($path)") }
        }

        val examples = documents("examples")
        val solutions = documents("solutions")
        val rules = documents("workflow")
        return buildList {
            add("examples/" to index("Examples", examples) + "\n" + index("Workflow rules", rules))
            add(
                "solutions/README.md" to
                    read("solutions/README.md") + "\n" + index("Solution files", solutions)
            )
            (examples + solutions + rules).forEach { path ->
                val fence = "~~~"
                add(
                    path to
                        "# ${path.substringAfterLast('/')}\n\n${fence}lcl\n${read(path).trimEnd('\n')}\n$fence\n"
                )
            }
        }
    }
}
