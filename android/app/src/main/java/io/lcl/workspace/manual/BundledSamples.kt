package io.lcl.workspace.manual

import io.lcl.workspace.workspace.ContentTopics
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

    fun destination(path: String, topics: ContentTopics): String =
        topics.byPath(path)?.let { "${it.id}/${path.substringAfterLast('/')}" } ?: path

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

        fun StringBuilder.links(paths: List<String>, namesOnly: Boolean = false) {
            paths.forEach { path ->
                val label =
                    if (namesOnly) path.substringAfterLast('/') else path.substringAfter('/')
                appendLine("- [$label]($path)")
            }
        }

        val examples = documents("examples")
        val solutions = documents("solutions")
        val rules = documents("workflow")
        val topics = ContentTopics.parse(read(ContentTopics.ASSET))
        return buildList {
            add(
                "examples/" to
                    buildString {
                        appendLine("# Examples\n\n- [Workflow rules](workflow/)\n\n## Examples\n")
                        links(examples)
                    }
            )
            add(
                "workflow/" to
                    buildString {
                        appendLine("# Workflow rules")
                        for ((topic, paths) in topics.grouped(rules, topics::byPath)) {
                            appendLine("\n## ${topic.label}\n")
                            links(paths, namesOnly = true)
                        }
                    }
            )
            val solutionIndex = buildString {
                appendLine(read("solutions/README.md"))
                appendLine("\n## Solution files\n")
                links(solutions)
            }
            add("solutions/README.md" to solutionIndex)
            add("solutions/" to solutionIndex)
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
