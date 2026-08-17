#!/usr/bin/env bash

set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
SRC_DIR="$ROOT_DIR/src/main/java"
OUT_DIR="$ROOT_DIR/out"
MAIN_CLASS="labtime.spaceship.Main"

if ! command -v javac >/dev/null 2>&1; then
    echo "Erro: 'javac' nao encontrado. Instale um JDK 17+ para compilar o projeto."
    exit 1
fi

if ! command -v java >/dev/null 2>&1; then
    echo "Erro: 'java' nao encontrado. Instale um JDK 17+ para executar o projeto."
    exit 1
fi

rm -rf "$OUT_DIR"
mkdir -p "$OUT_DIR"

javac -d "$OUT_DIR" $(find "$SRC_DIR" -name "*.java" | sort)
java -cp "$OUT_DIR" "$MAIN_CLASS"
