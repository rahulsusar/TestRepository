#!/usr/bin/env bash
# Run every learning project demo (requires JDK 25).
set -euo pipefail
cd "$(dirname "$0")"

if ! java -version 2>&1 | grep -q '"25'; then
  echo "JDK 25 required. Current:"
  java -version
  exit 1
fi

modules=(
  01-basics
  02-oop
  03-interfaces-enums
  04-strings-text
  05-arrays-collections
  06-generics
  07-exceptions
  08-io-nio
  09-lambda-streams
  10-optional-datetime
  11-concurrency
  12-modern-java
  13-jpms-modules
  14-java25-features
  15-annotations-reflection
  16-security-crypto
)

mvn -q compile

for m in "${modules[@]}"; do
  echo
  echo "########## $m ##########"
  if [[ "$m" == "14-java25-features" ]]; then
    mvn -q -pl "$m" exec:exec
  else
    mvn -q -pl "$m" exec:java
  fi
done

echo
echo "All demos finished."
