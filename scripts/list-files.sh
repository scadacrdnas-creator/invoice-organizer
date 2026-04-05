#!/bin/bash

# List all Kotlin source files with line counts

echo "Invoice Organizer - Source Files"
echo "================================"
echo ""

find app/src/main/java -name "*.kt" -type f | while read file; do
    lines=$(wc -l < "$file")
    echo "$lines $file"
done | sort -rn | column -t

echo ""
echo "================================"
echo "Total Kotlin files: $(find app/src/main/java -name "*.kt" | wc -l)"
echo "Total lines: $(find app/src/main/java -name "*.kt" -exec cat {} + | wc -l)"
