#!/bin/bash
# Usage: bash make_day.sh 2     (creates daily-log/Day-002/README.md)
if [ -z "$1" ]; then echo "Usage: bash make_day.sh <day-number>"; exit 1; fi
n=$(printf "%03d" "$1")
d="daily-log/Day-$n"
if [ -d "$d" ]; then echo "$d already exists"; exit 1; fi
mkdir -p "$d"
sed -e "s/XXX/$n/" -e "s/YYYY-MM-DD/$(date +%F)/" daily-log/TEMPLATE.md > "$d/README.md"
echo "Created $d  -  now add a row to the progress table in README.md"
