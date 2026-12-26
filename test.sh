#!/bin/sh
set -e
mkdir -p out
javac -encoding UTF-8 -d out src/app/retok/*.java test/app/retok/*.java
java -cp out app.retok.FeedFilterTest
