//! Where this test run's own binaries are.

use std::path::PathBuf;

/// The directory holding the `lcl` this test run built.
///
/// `CARGO_BIN_EXE_lcl` is only defined inside the binary's own package, so it
/// is found from this test executable: the profile directory is the nearest
/// one above it that holds `lcl`. How far above differs between Cargo
/// versions: `deps/<test>` before 1.101, `build/<package>/<hash>/out/<test>`
/// since.
pub fn built() -> PathBuf {
    let test = std::env::current_exe().expect("the test executable has a path");
    test.ancestors()
        .skip(1)
        .find(|directory| directory.join("lcl").is_file())
        .unwrap_or_else(|| {
            panic!(
                "lcl was not built beside {}; run the workspace tests with --all-targets",
                test.display()
            )
        })
        .to_path_buf()
}
