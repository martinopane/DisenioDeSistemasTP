#!/bin/sh

printf "%s %s\n" "$(date)" "java -jar agregador.jar"
java -jar agregador.jar --leer_fuentes_disponibles