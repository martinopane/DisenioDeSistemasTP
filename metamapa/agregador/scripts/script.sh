#!/bin/sh

printf "%s %s\n" "$(date)" "java -jar agregador.jar"

export JAVA_TOOL_OPTIONS="${EXEC_JAVA_TOOL_OPTIONS}" && \
java -jar agregador.jar --leer_fuentes_disponibles