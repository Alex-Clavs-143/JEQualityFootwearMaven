#!/usr/bin/env bash
DIR="$(cd "$(dirname "$0")" && pwd)"
cd "$DIR" || exit 1
exec java -jar "$DIR/JEQualityFootwear-1.0.0.jar" "$@"
