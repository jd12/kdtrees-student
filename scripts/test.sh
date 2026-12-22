#!/bin/bash
# Compile the project and run its tests.
#   bash scripts/test.sh            every test
#   bash scripts/test.sh KdTreeTest    one test class
cd "$(dirname "$0")/.."
# Windows (Git Bash) separates classpath entries with ; and everything else with :
case "$(uname -s)" in MINGW*|MSYS*|CYGWIN*) S=";" ;; *) S=":" ;; esac
LIBS=$(ls libs/*.jar | tr '\n' "$S")
rm -rf out && mkdir -p out
if ! javac -g -nowarn -Xlint:none -XDsuppressNotes -d out -cp "$LIBS" $(find src/main/java src/test/java -name '*.java') scripts/RunTests.java; then
  echo
  echo "It does not compile, so nothing could run. Read the FIRST error."
  exit 1
fi
if [ $# -gt 0 ]; then
  T=""
  for n in "$@"; do F=$(cd src/test/java && find . -name "$n.java" | head -1); [ -z "$F" ] && { echo "There is no test class named $n."; exit 1; }; T="$T $F"; done
else
  T=$(cd src/test/java && grep -rl '@Test' . | sort)
fi
T=$(echo "$T" | tr ' ' '\n' | sed 's#^\./##; s#/#.#g; s#\.java$##')
java -Djava.awt.headless=true -cp "out${S}$LIBS" RunTests $T
