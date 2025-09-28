# Nombres
service := 'metamapa'
environment := 'dev'
docker := "docker"

# Al ejecutar `just` sin comandos muestra el listado de comandos disponibles
_default:
    @just --list --unsorted

#: Construir las imagenes
build:
    {{docker}} \
    compose \
    --progress plain \
    -f docker-compose.yml -f docker-compose.{{environment}}.yml \
    build \
    --build-arg env={{environment}} \
    --build-arg debug='0' \
    2>&1 | tee build.log
#--no-cache

#: Iniciar el backend
deploy:
    {{docker}} \
    compose \
    --progress plain \
    -f docker-compose.yml -f docker-compose.{{environment}}.yml \
    up \
    -d

#: Detener el backend
down:
    {{docker}} \
    compose \
    -f docker-compose.yml -f docker-compose.{{environment}}.yml \
    down

#: Reiniciar el backend
restart: down deploy
# {{docker}} compose -f docker-compose.yml -f docker-compose.{{environment}}.yml restart

#- Logs -#

#: Mostrar logs de la base de datos
logs:
    {{docker}} \
    compose \
    logs \
    --follow

#- Utiles -#

#: Ejecuta bash dentro del contenedor
bash:
    {{docker}} \
    compose \
    exec \
    -it \
    {{service}} \
    bash
