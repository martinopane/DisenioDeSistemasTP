#!/bin/bash
#set -e

date +%Y%m%d-%H%M%S
printf "APP_ENV: %s\n" "$APP_ENV"
printf "APP_DEBUG: %s\n" "$APP_DEBUG"

if [ "$APP_ENV" = "dev" ]; then
    update-ca-certificates
    if [ "$APP_DEBUG" = "1" ]; then
        :
    fi
else
    :
fi

# Logs al stdout de Docker para monitoreo
#tail -F /var/log/foobar.log | stdbuf -oL sed 's?^?[un/log] ?' >> /proc/1/fd/1 2>&1 &

# Guarda las variables de entorno
env >> /etc/environment

cp -rf /home/app/target/ /app/
rm -rf /home/app/target/

export JAVA_TOOL_OPTIONS="${RUN_JAVA_TOOL_OPTIONS}" && \
exec java -jar cargador_dinamico.jar
#java -jar cargador_dinamico.jar