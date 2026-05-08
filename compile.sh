#!/bin/bash
# ──────────────────────────────────────────
# compile.sh — Compile the Student Bio Data System
# ──────────────────────────────────────────

set -e

PROJECT_DIR="$(cd "$(dirname "$0")" && pwd)"
SRC_DIR="$PROJECT_DIR/src/main/java"
RES_DIR="$PROJECT_DIR/src/main/resources"
OUT_DIR="$PROJECT_DIR/out"
LIB_DIR="$PROJECT_DIR/lib"

# Check for PostgreSQL JDBC driver
PG_JAR=$(find "$LIB_DIR" -name "postgresql-*.jar" 2>/dev/null | head -1)

if [ -z "$PG_JAR" ]; then
    echo "[WARN] PostgreSQL JDBC driver not found in lib/"
    echo "   Downloading postgresql-42.7.4.jar ..."
    curl -sL "https://jdbc.postgresql.org/download/postgresql-42.7.4.jar" \
         -o "$LIB_DIR/postgresql-42.7.4.jar"
    PG_JAR="$LIB_DIR/postgresql-42.7.4.jar"
    echo "[OK] Downloaded to $PG_JAR"
fi

# Clean previous build
rm -rf "$OUT_DIR"
mkdir -p "$OUT_DIR"

# Compile
echo "Compiling..."
find "$SRC_DIR" -name "*.java" > /tmp/student_sources.txt
javac -cp "$PG_JAR" -d "$OUT_DIR" @/tmp/student_sources.txt

# Copy resources to output
cp -r "$RES_DIR"/* "$OUT_DIR/" 2>/dev/null || true

echo "[OK] Build successful!  Output: $OUT_DIR"
echo "   Run with:  ./run.sh"
