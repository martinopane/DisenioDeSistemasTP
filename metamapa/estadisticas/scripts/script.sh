#!/bin/sh

printf "%s %s\n" "$(date)" "java -jar estadisticas.jar"
java -jar estadisticas.jar --generar_estadisticas