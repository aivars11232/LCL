//! Shared topic names for project layouts and browsing.
use std::sync::OnceLock;

pub const CATALOG: &str = include_str!("../catalog/topics.json");

pub struct Topic {
    pub id: String,
    pub label: String,
    names: Vec<String>,
}

pub fn all() -> &'static [Topic] {
    static TOPICS: OnceLock<Vec<Topic>> = OnceLock::new();
    TOPICS.get_or_init(|| {
        let catalog = lcl_spec::json::parse(CATALOG).expect("valid topic catalog");
        catalog
            .as_array()
            .expect("topic array")
            .iter()
            .map(|entry| {
                let field = |key| entry.get(key).expect("topic field");
                Topic {
                    id: field("id").as_str().expect("topic id").to_string(),
                    label: field("label").as_str().expect("topic label").to_string(),
                    names: field("names")
                        .as_array()
                        .expect("topic names")
                        .iter()
                        .map(|name| name.as_str().expect("topic name").to_string())
                        .collect(),
                }
            })
            .collect()
    })
}

/// Match bundled stems, part roles and the existing Ivory Master IDs.
pub fn by_name(name: &str) -> Option<&'static Topic> {
    let name = name
        .strip_prefix("kind.part.")
        .or_else(|| name.strip_prefix("kind."))
        .unwrap_or(name);
    let name = name
        .strip_suffix(".lcl.txt")
        .or_else(|| name.strip_suffix(".lcl"))
        .unwrap_or(name)
        .replace('-', "_")
        .to_ascii_lowercase();
    let name = name.strip_prefix("ivory_").unwrap_or(&name);
    let name = if let Some(workflow) = name.strip_prefix("workflow_") {
        match workflow.split_once('_') {
            Some((index, rest)) if index.bytes().all(|ch| ch.is_ascii_digit()) => rest,
            _ => workflow,
        }
    } else {
        name
    };
    let name = if name
        .strip_prefix("task_")
        .is_some_and(|number| !number.is_empty() && number.bytes().all(|ch| ch.is_ascii_digit()))
    {
        "task"
    } else {
        name
    };
    all()
        .iter()
        .find(|topic| topic.id == name || topic.names.iter().any(|stem| stem == name))
}

/// In a topic view, the document name takes precedence over its folders.
pub fn by_path(path: &str) -> Option<&'static Topic> {
    path.rsplit('/').find_map(by_name)
}
