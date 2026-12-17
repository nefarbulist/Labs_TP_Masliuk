#!/bin/bash
set -e
cd "$(dirname "$0")"
mkdir -p .lib out
get() {
    file=".lib/${1##*/}.jar"
    if [ ! -s "$file" ]; then
        curl -fsSL "https://repo.maven.apache.org/maven2/$1.jar" -o "$file.tmp"
        mv "$file.tmp" "$file"
    fi
}
get com/j256/ormlite/ormlite-jdbc/6.1/ormlite-jdbc-6.1
get com/h2database/h2/2.2.224/h2-2.2.224
javac -encoding UTF-8 -cp '.lib/*' -d out *.java
java -cp 'out:.lib/*' lab7.Lab7
