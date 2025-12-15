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

mkdir -p /var/log/metamapa/agregador/
touch /var/log/metamapa/agregador/agregador.log
chown -R root:root /var/log/metamapa/agregador/

touch /var/log/cron/script.log
chown root:root /var/log/cron/script.log
chmod 644 /var/log/cron/script.log

cron

# Logs al stdout de Docker para monitoreo
tail -F /var/log/metamapa/agregador/agregador.log | stdbuf -oL sed 's?^?[agregador] ?' >> /proc/1/fd/1 2>&1 &
tail -F /var/log/cron/script.log | stdbuf -oL sed 's?^?[script] ?' >> /proc/1/fd/1 2>&1 &

# Guarda las variables de entorno
env >> /etc/environment

cp -rf /home/app/target/ /app/
rm -rf /home/app/target/

export JAVA_TOOL_OPTIONS="${RUN_JAVA_TOOL_OPTIONS}" && \
exec java -jar agregador.jar


echo "⏰ [ENTRYPOINT] Iniciando servicio Cron..."
service cron start || echo "⚠️ No se pudo iniciar cron con 'service', intentando ejecución directa..." && cron


echo "🚀 [ENTRYPOINT] Iniciando Agregador con Logs de DEBUG..."


exec java \
     -Djava.security.egd=file:/dev/./urandom \
     -Dorg.slf4j.simpleLogger.defaultLogLevel=info \
     -Dorg.slf4j.simpleLogger.log.com.zaxxer.hikari=debug \
     -Dorg.slf4j.simpleLogger.log.org.hibernate.engine.jdbc.connections=debug \
     -jar /app/target/agregador.jar

java -Djava.security.egd=file:/dev/./urandom -jar /opt/app/target/agregador-1.0.jar
docker exec -it agregador-dev jstack <PID>


