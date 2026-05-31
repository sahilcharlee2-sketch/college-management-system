#!/bin/bash
# Run GUI (requires Java 11+ with jdk.compiler module)
cd "$(dirname "$0")"
java --add-modules jdk.compiler Bootstrap.java
java -cp build/classes cms.view.MainApp
