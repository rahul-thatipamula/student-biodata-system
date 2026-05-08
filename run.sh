#!/bin/bash
# ──────────────────────────────────────────
# run.sh — Run the Student Bio Data System
# ──────────────────────────────────────────

PROJECT_DIR="$(cd "$(dirname "$0")" && pwd)"
OUT_DIR="$PROJECT_DIR/out"
LIB_DIR="$PROJECT_DIR/lib"

PG_JAR=$(find "$LIB_DIR" -name "postgresql-*.jar" 2>/dev/null | head -1)

if [ ! -d "$OUT_DIR" ]; then
    echo "[ERROR] Build not found. Run ./compile.sh first."
    exit 1
fi

if [ -z "$PG_JAR" ]; then
    echo "[ERROR] PostgreSQL JDBC driver not found in lib/. Run ./compile.sh first."
    exit 1
fi

java -cp "$OUT_DIR:$PG_JAR" com.student.App
