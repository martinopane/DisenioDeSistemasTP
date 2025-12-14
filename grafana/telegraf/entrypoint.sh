#!/bin/sh
# filepath: ./grafana/telegraf/entrypoint.sh

# Obtener el GID del socket de Docker
#DOCKER_GID=$(stat -c '%g' /var/run/docker.sock)

#printf "Docker socket GID: %s\n" "$DOCKER_GID"

#id telegraf

# Asignar el GID del socket de Docker al usuario 'telegraf'
usermod -g root telegraf
#id telegraf
#getent group 0

#chmod 666 /var/run/docker.sock

#sleep 10

# Ejecutar el proceso principal de Telegraf
exec su -s /bin/sh telegraf -c "/usr/bin/telegraf $*"
#if [ -z "$@" ]; then
    #exec su -s /bin/sh telegraf -c "/usr/bin/telegraf"
#else
    #exec su -s /bin/sh telegraf -c "/usr/bin/telegraf $@"
#fi