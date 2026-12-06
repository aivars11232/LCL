package io.lcl.workspace.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.unit.dp
import io.lcl.workspace.workspace.ContentTopic
import io.lcl.workspace.workspace.ContentTopics

@Composable
internal fun <T> TopicMenuItems(
    groups: List<Pair<ContentTopic, List<T>>>,
    name: (T) -> String,
    tag: (T) -> String,
    onChoose: (T) -> Unit,
) {
    var open by remember { mutableStateOf<String?>(null) }
    for ((topic, items) in groups) {
        val expanded = open == topic.id
        DropdownMenuItem(
            text = { Text((if (expanded) "▾ " else "▸ ") + topic.label) },
            onClick = { open = if (expanded) null else topic.id },
            modifier =
                Modifier.testTag("topic:${topic.id}").semantics {
                    stateDescription = if (expanded) "Expanded" else "Collapsed"
                },
        )
        if (expanded) {
            for (item in items) {
                DropdownMenuItem(
                    text = { Text(name(item), Modifier.padding(start = 16.dp)) },
                    onClick = { onChoose(item) },
                    modifier = Modifier.testTag(tag(item)),
                )
            }
        }
    }
}

@Composable
internal fun TopicFilePreview(topics: ContentTopics, paths: List<String>) {
    var expanded by remember { mutableStateOf<String?>(null) }
    for ((topic, items) in topics.grouped(paths, topics::byPath)) {
        val open = expanded == topic.id
        TextButton(
            onClick = { expanded = if (open) null else topic.id },
            modifier =
                Modifier.testTag("preview_topic:${topic.id}").semantics {
                    stateDescription = if (open) "Expanded" else "Collapsed"
                },
        ) {
            Text((if (open) "▾ " else "▸ ") + topic.label)
        }
        if (open) {
            for (path in items) {
                Text(
                    path.substringAfterLast('/'),
                    Modifier.padding(start = 24.dp),
                    style = MaterialTheme.typography.bodySmall,
                )
            }
        }
    }
}
