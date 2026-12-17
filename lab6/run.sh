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
get org/junit/platform/junit-platform-console-standalone/1.10.2/junit-platform-console-standalone-1.10.2
get org/mockito/mockito-core/4.11.0/mockito-core-4.11.0
get net/bytebuddy/byte-buddy/1.14.12/byte-buddy-1.14.12
get net/bytebuddy/byte-buddy-agent/1.14.12/byte-buddy-agent-1.14.12
get org/objenesis/objenesis/3.3/objenesis-3.3
javac -encoding UTF-8 -cp '.lib/*' -d out *.java
java -cp 'out:.lib/*' org.junit.platform.console.ConsoleLauncher execute -c lab6.BankAccountTest
