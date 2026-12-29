//! Printing for the command-line programs.
//!
//! The standard `println!` panics when the text cannot be written, so
//! `lcl help | head -1` ended in a crash message and exit code 101. Here a
//! reader that has gone away is ordinary: the rest of the output is dropped
//! and the program keeps its own exit code. Any other failed write, a full
//! disk for one, is reported once and turned into a failure by [`finish`].
//!
//! It lives in this crate only because this is the one crate every program
//! already depends on. It has nothing to do with the specification.

use std::fmt;
use std::io::{ErrorKind, Write};
use std::process::ExitCode;
use std::sync::atomic::{AtomicBool, Ordering};

static UNWRITTEN: AtomicBool = AtomicBool::new(false);

/// Write to standard output. Called through [`crate::out`] and
/// [`crate::outln`].
pub fn write_out(text: fmt::Arguments<'_>) {
    let mut out = std::io::stdout().lock();
    let Err(error) = out.write_fmt(text).and_then(|()| out.flush()) else {
        return;
    };
    if error.kind() != ErrorKind::BrokenPipe && !UNWRITTEN.swap(true, Ordering::Relaxed) {
        write_err(format_args!("cannot write the output: {error}\n"));
    }
}

/// Write to standard error. A failure has nowhere left to be reported.
pub fn write_err(text: fmt::Arguments<'_>) {
    let _ = std::io::stderr().lock().write_fmt(text);
}

/// The program's exit code: `code`, or `unwritten` when output was lost.
pub fn finish(code: ExitCode, unwritten: u8) -> ExitCode {
    if UNWRITTEN.load(Ordering::Relaxed) {
        ExitCode::from(unwritten)
    } else {
        code
    }
}

/// `print!` that does not panic.
#[macro_export]
macro_rules! out {
    ($($text:tt)*) => { $crate::terminal::write_out(format_args!($($text)*)) };
}

/// `println!` that does not panic.
#[macro_export]
macro_rules! outln {
    () => { $crate::terminal::write_out(format_args!("\n")) };
    ($($text:tt)*) => {
        $crate::terminal::write_out(format_args!("{}\n", format_args!($($text)*)))
    };
}

/// `eprintln!` that does not panic.
#[macro_export]
macro_rules! errln {
    ($($text:tt)*) => {
        $crate::terminal::write_err(format_args!("{}\n", format_args!($($text)*)))
    };
}
