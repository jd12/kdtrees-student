#!/bin/bash
# Compile the project and run one program.
#   bash scripts/run.sh RangeSearchVisualizer kdtree-test-files/circle100.txt [arguments]
if [ $# -eq 0 ]; then echo "Which program? For example: bash scripts/run.sh RangeSearchVisualizer kdtree-test-files/circle100.txt"; exit 1; fi
cd "$(dirname "$0")/.."
# Windows (Git Bash) separates classpath entries with ; and everything else with :
case "$(uname -s)" in MINGW*|MSYS*|CYGWIN*) S=";" ;; *) S=":" ;; esac
LIBS=$(ls libs/*.jar | tr '\n' "$S")
rm -rf out && mkdir -p out
if ! javac -g -nowarn -Xlint:none -XDsuppressNotes -d out -cp "$LIBS" $(find src/main/java src/test/java -name '*.java'); then
  echo
  echo "It does not compile, so nothing could run. Read the FIRST error."
  exit 1
fi
MAIN="$1"; shift
exec java -cp "out${S}$LIBS" "$MAIN" "$@"
