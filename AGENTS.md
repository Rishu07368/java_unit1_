# Project Memory — Java Textbook

## Project Overview
A comprehensive university-level Java programming textbook written in Hinglish,
formatted as a single self-contained HTML file (`java-textbook.html`).

## Key Facts
- **Final output**: `/workspace/project/java-textbook.html` (~484KB, ~9070 lines, self-contained with embedded CSS)
- **Java toolchain**: OpenJDK 21 installed via apt (openjdk-21-jdk, default-jdk). `java`/`javac` work.
- **Structure**: 3 Parts, 18 chapters + Master Revision + Final Test (answer key). 20 `class="chapter"` sections total.
- **Content stats**: 235 code blocks, 49 tables, 110 callouts, 42 ASCII diagrams, 17 dry-run tables, 21 solution boxes.
- **TOC**: 19 clickable anchor links, all verified to resolve.

## Architecture / Build
- Chapter content is authored in separate files (`ch1.html`..`ch18.html`, `part1-intro.html`, `part2-intro.html`, `part3-intro.html`, `master1.html`, `master2.html`) and assembled into `java-textbook.html` via `assemble.py`.
- `assemble.py` is idempotent: handles both the fresh skeleton (`<div id="content"></div>` placeholder) and already-filled files (rebuilds content between `<div id="content">` and `</body>`).
- Head of skeleton has net 1 open `<div>` (`#main`); tail must close `#content` only (1 `</div>` before `</body>`).
- **To rebuild after editing chapters**: run `python3 assemble.py`.

## Verification
- ALL Java code examples compiled and run with Java 21; documented outputs match actual execution.
- Verification source files in `/workspace/project/src/` (33 `.java` files, `.class` files cleaned up).
- HTML validated with Python `html.parser`: 0 nesting errors, 0 unclosed tags.

## Code Style / Conventions Used
- Hinglish explanations (English for Java terminology/keywords, Hindi for intuition).
- Syntax highlighting via `<span class="tok-kw|tok-fn|tok-typ|tok-str|tok-num|tok-com">`.
- Callout classes: `callout-intuition`, `callout-mistake`, `callout-remember`, `callout-hood` (under the hood), `callout-exam`.
- Difficulty tags: `<span class="level-tag level-1..5">`.
- Section numbering: `<h3>` for main sections (X.Y), `<h4>` for subsections (X.Y.Z).

## Recurring Pitfalls (watch for these)
- **Level-tag typos**: malformed `<span class="level-ta` truncation, or `</p>` used on `<li>` items in learning-objective `<ul>` lists. Grep for these when adding chapters.
- **Heading open/close mismatch**: `<h3>...</h4>` or vice versa. Grep: `grep -rEn '<h3>[^<]*</h4>|<h4>[^<]*</h3>' ch*.html`.
- **Unclosed `<span>` in `<pre>` code blocks** (especially comment spans split across the end of a line). Validate after edits.
- **Section numbering gaps**: when inserting an `<h4>` summary table, renumber subsequent sections.

## Validation Commands
- HTML nesting: see `assemble.py`-adjacent validation snippet using `html.parser`.
- Tag balance: `python3 -c` counting `<tag>` vs `</tag>` for div/table/pre/ul/ol.
- TOC anchors: verify every `href="#X"` has matching `id="X"`.
- Java examples: `cd src && javac *.java && java <ClassName>` for each.
