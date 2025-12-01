#!/bin/bash
# Script to run Kombla Game
cd "$(dirname "$0")"
mvn exec:exec -Dexec.executable=java -Dexec.args="-classpath %classpath net.thevpc.gaming.atom.examples.kombla.KomblaGame"
