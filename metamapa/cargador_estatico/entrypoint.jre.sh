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

mkdir -p /var/log/metamapa/cargador_estatico/
touch /var/log/metamapa/cargador_estatico/cargador_estatico.log
chown -R root:root /var/log/metamapa/cargador_estatico/

# Logs al stdout de Docker para monitoreo
tail -F /var/log/metamapa/cargador_estatico/cargador_estatico.log | stdbuf -oL sed 's?^?[cargador_estatico] ?' >> /proc/1/fd/1 2>&1 &

# Guarda las variables de entorno
env >> /etc/environment

cp -rf /home/app/target/ /app/
rm -rf /home/app/target/

export JAVA_TOOL_OPTIONS="${RUN_JAVA_TOOL_OPTIONS}" && \
exec java -jar cargador_estatico.jar
#java -jar cargador_estatico.jar