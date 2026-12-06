package io.lcl.workspace.workspace

import io.lcl.workspace.remote.str
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonArray
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.JsonPrimitive

data class ContentTopic(val id: String, val label: String, val names: List<String>)

class ContentTopics(private val topics: List<ContentTopic> = emptyList()) {
    private val other = ContentTopic("other", "Other files", emptyList())

    fun byName(value: String): ContentTopic? {
        var name =
            value
                .removePrefix("kind.part.")
                .removePrefix("kind.")
                .removeSuffix(".lcl.txt")
                .removeSuffix(".lcl")
                .replace('-', '_')
                .lowercase()
                .removePrefix("ivory_")
        if (name.startsWith("workflow_")) {
            name = name.removePrefix("workflow_").replaceFirst(Regex("^\\d+_"), "")
        }
        if (name.matches(Regex("task_\\d+"))) name = "task"
        return topics.find { it.id == name || name in it.names }
    }

    fun byPath(path: String): ContentTopic? =
        path.split('/').asReversed().firstNotNullOfOrNull(::byName)

    fun <T> grouped(
        items: List<T>,
        classify: (T) -> ContentTopic?,
    ): List<Pair<ContentTopic, List<T>>> {
        val found = items.groupBy { classify(it) ?: other }
        return (topics + other).mapNotNull { topic -> found[topic]?.let { topic to it } }
    }

    companion object {
        const val ASSET = "topics.json"

        fun parse(source: String): ContentTopics {
            val catalog = Json.parseToJsonElement(source) as JsonArray
            return ContentTopics(
                catalog.map { item ->
                    val row = item as JsonObject
                    ContentTopic(
                        requireNotNull(row.str("id")),
                        requireNotNull(row.str("label")),
                        (row["names"] as JsonArray).map { (it as JsonPrimitive).content },
                    )
                }
            )
        }
    }
}
