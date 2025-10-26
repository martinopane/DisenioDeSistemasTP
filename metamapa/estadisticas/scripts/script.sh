#!/bin/sh

printf "%s %s\n" "$(date)" "java -jar estadisticas.jar"

export JAVA_TOOL_OPTIONS="${EXEC_JAVA_TOOL_OPTIONS}" && \
java -jar estadisticas.jar --generar_estadisticas