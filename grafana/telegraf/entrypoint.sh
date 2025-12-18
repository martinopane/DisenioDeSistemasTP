#!/bin/sh
# filepath: ./grafana/telegraf/entrypoint.sh

id telegraf
ls -l /var/run/docker.sock

# Obtener el GID del socket de Docker
DOCKER_GID=$(stat -c '%g' /var/run/docker.sock)
printf "Docker socket GID: %s\n" "$DOCKER_GID"

# Asignar el GID del socket de Docker al usuario 'telegraf'
groupmod -g "$DOCKER_GID" docker || groupadd -g "$DOCKER_GID" docker
usermod -aG "$DOCKER_GID" telegraf

#usermod -g root telegraf
#getent group 0

id telegraf
ls -l /var/run/docker.sock

#sleep 10

# Ejecutar el proceso principal de Telegraf
exec su -s /bin/sh telegraf -c "/usr/bin/telegraf $*"
#if [ -z "$@" ]; then
    #exec su -s /bin/sh telegraf -c "/usr/bin/telegraf"
#else
    #exec su -s /bin/sh telegraf -c "/usr/bin/telegraf $@"
#fi