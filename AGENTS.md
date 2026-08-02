# AGENTS.md

## Cursor Cloud specific instructions

This repository is a minimal "testing GitHub" sandbox. It has no package manager,
build system, test suite, or lint config. It contains two independent toy programs
under `TestingGitHub/`:

- `TestingGitHub/Hello.rb` — a Ruby "Hello, World" script. This is the runnable
  application. Run it with `ruby TestingGitHub/Hello.rb`. Syntax-check (closest
  thing to a lint) with `ruby -c TestingGitHub/Hello.rb`.
- `TestingGitHub/GitHub.cpp` — a C++ program written in legacy Visual Studio /
  MSVC style using non-standard `void main(void)`. Conforming compilers
  (`g++` 13, `clang++`) reject this with a hard error (`'::main' must return 'int'`),
  and `-fpermissive` does NOT downgrade it. Do not "fix" the source to make it
  build — that is a pre-existing code characteristic, not an environment issue.
  The `g++` toolchain itself is present and works on standard C++.

### Toolchain / runtime

- `ruby` (system package, apt `ruby-full`) is required to run `Hello.rb`.
- `g++` / `gcc` / `clang++` / `make` are preinstalled in the base image.

There are no services, servers, or dependency-install steps beyond having `ruby`
available. The startup update script only ensures `ruby` is present if the base
snapshot ever lacks it; there are no codebase-managed dependencies to install.
