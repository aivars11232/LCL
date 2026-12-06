//! Embed the Users Manual snapshot: every top-level `*.md` file of the
//! repository's `users_manual/`, in byte order of name, plus its manifest.
//! The desktop manual window serves exactly these bytes, offline.

use std::fmt::Write as _;
use std::path::{Path, PathBuf};

fn linked_inputs(dir: &Path, prefix: &str, files: &mut Vec<(String, PathBuf)>) {
    let mut entries: Vec<_> = std::fs::read_dir(dir)
        .unwrap_or_else(|e| panic!("{}: {e}", dir.display()))
        .map(|entry| entry.unwrap())
        .collect();
    entries.sort_by_key(|entry| entry.file_name());
    for entry in entries {
        let name = entry.file_name().into_string().expect("UTF-8 manual path");
        let path = format!("{prefix}/{name}");
        let kind = entry.file_type().unwrap();
        if kind.is_dir() {
            linked_inputs(&entry.path(), &path, files);
        } else if kind.is_file() && (name.ends_with(".lcl") || name.ends_with(".lcl.txt")) {
            files.push((path, entry.path()));
        }
    }
}

fn main() {
    let manifest_dir = PathBuf::from(std::env::var_os("CARGO_MANIFEST_DIR").unwrap());
    let manual = manifest_dir.join("../../../users_manual");
    println!("cargo:rerun-if-changed={}", manual.display());
    let mut names: Vec<String> = std::fs::read_dir(&manual)
        .unwrap_or_else(|e| panic!("{}: {e}", manual.display()))
        .filter_map(|entry| entry.ok())
        .filter(|entry| entry.path().is_file())
        .filter_map(|entry| entry.file_name().into_string().ok())
        .filter(|name| name.ends_with(".md"))
        .collect();
    names.sort();
    let mut out = String::from("pub const FILES: &[(&str, &str)] = &[\n");
    for name in &names {
        let path = manual.join(name).canonicalize().unwrap();
        println!("cargo:rerun-if-changed={}", path.display());
        writeln!(
            out,
            "    ({name:?}, include_str!({:?})),",
            path.display().to_string()
        )
        .unwrap();
    }
    out.push_str("];\n");
    let workflow = manifest_dir.join("../../../workflow");
    println!("cargo:rerun-if-changed={}", workflow.display());
    let mut linked = Vec::new();
    linked_inputs(&manual.join("examples"), "examples", &mut linked);
    linked_inputs(&manual.join("solutions"), "solutions", &mut linked);
    linked_inputs(&workflow, "workflow", &mut linked);
    out.push_str("pub const LINKED_INPUTS: &[(&str, &str)] = &[\n");
    for (name, path) in linked {
        writeln!(
            out,
            "    ({name:?}, include_str!({:?})),",
            path.canonicalize().unwrap().display().to_string()
        )
        .unwrap();
    }
    out.push_str("];\n");
    writeln!(
        out,
        "pub const SOLUTIONS: &str = include_str!({:?});",
        manual
            .join("solutions/README.md")
            .canonicalize()
            .unwrap()
            .display()
            .to_string()
    )
    .unwrap();
    let manifest = manual.join("MANIFEST.json").canonicalize().unwrap();
    println!("cargo:rerun-if-changed={}", manifest.display());
    writeln!(
        out,
        "pub const MANIFEST: &str = include_str!({:?});",
        manifest.display().to_string()
    )
    .unwrap();
    let dest = PathBuf::from(std::env::var_os("OUT_DIR").unwrap()).join("manual_files.rs");
    std::fs::write(dest, out).unwrap();
}
