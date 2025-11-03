#set windows-shell := ['bash', '-c']

# Variables de configuracion
app_env := 'dev'

agregador_service := 'agregador'
agregador_exec_user := 'root'

cargador_dinamico_service := 'cargador_dinamico_1'
cargador_dinamico_exec_user := 'root'

cargador_estatico_service := 'cargador_estatico_1'
cargador_estatico_exec_user := 'root'

cargador_proxy_service := 'cargador_proxy_1'
cargador_proxy_exec_user := 'root'

estadisticas_service := 'estadisticas'
estadisticas_exec_user := 'root'

db_service := 'db_metamapa'
db_exec_user := 'root'

db_host := 'localhost'
db_port := '3330'
db_user := 'root'
db_pass := 'foobarbaz'
db_schema := 'agregador'
db_dump_schemas := 'agregador estadisticas cargador_dinamico_1'

db_host_client_program := 'mysql'
db_exec_client_program := 'mariadb'
db_host_dump_program := 'mysqldump'
db_exec_dump_program := 'mariadb-dump'
db_dump_options := '--add-drop-database --add-drop-table --triggers --add-drop-trigger --routines --events'
db_dump_path := './db/dumps'

docker := 'docker'

# Al ejecutar `just` sin comandos muestra el listado de comandos disponibles
_default:
    @just --list --unsorted

#: Construir las imagenes base
build:
    {{docker}} \
    compose \
    --progress plain \
    -f docker-compose.yml -f docker-compose.{{app_env}}.yml \
    build \
    --build-arg app_env={{app_env}} \
    --build-arg app_debug='0'
#--no-cache

#: Contruir las imagenes con debugger
build-debug:
    {{docker}} \
    compose \
    --progress plain \
    -f docker-compose.yml -f docker-compose.{{app_env}}.yml \
    build \
    --build-arg app_env={{app_env}} \
    --build-arg app_debug='1'
#--no-cache

#: Iniciar el backend
deploy:
    {{docker}} \
    compose \
    --progress plain \
    -f docker-compose.yml -f docker-compose.{{app_env}}.yml \
    up \
    -d

#: Detener el backend
down:
    {{docker}} \
    compose \
    -f docker-compose.yml -f docker-compose.{{app_env}}.yml \
    down

#: Reiniciar el backend
restart: down deploy
# {{docker}} compose -f docker-compose.yml -f docker-compose.{{app_env}}.yml restart

logs:
    {{docker}} \
    compose \
    logs \
    --follow


agregador-logs:
    {{docker}} \
    compose \
    logs \
    --follow \
    {{agregador_service}}

# Ejecutar comando dentro de contenedor
agregador-exec +command:
    {{docker}} \
    compose \
    exec \
    --user {{agregador_exec_user}} \
    {{agregador_service}} \
    {{command}}

#: Ejecuta una shell/consola/terminal dentro del contenedor
agregador-exec-shell:
    {{docker}} \
    compose \
    exec \
    -i -t \
    --user {{agregador_exec_user}} \
    {{agregador_service}} \
    bash

agregador-exec-script:
    MSYS_NO_PATHCONV=1 \
    {{docker}} \
    compose \
    exec \
    -i -t \
    --user {{agregador_exec_user}} \
    {{agregador_service}} \
    /bin/sh -c '/home/scripts/script.sh'


cargador_dinamico-logs:
    {{docker}} \
    compose \
    logs \
    --follow \
    {{cargador_dinamico_service}}

# Ejecutar comando dentro de contenedor
cargador_dinamico-exec +command:
    {{docker}} \
    compose \
    exec \
    --user {{cargador_dinamico_exec_user}} \
    {{cargador_dinamico_service}} \
    {{command}}

#: Ejecuta una shell/consola/terminal dentro del contenedor
cargador_dinamico-exec-shell:
    {{docker}} \
    compose \
    exec \
    -i -t \
    --user {{cargador_dinamico_exec_user}} \
    {{cargador_dinamico_service}} \
    bash


cargador_estatico-logs:
    {{docker}} \
    compose \
    logs \
    --follow \
    {{cargador_estatico_service}}

# Ejecutar comando dentro de contenedor
cargador_estatico-exec +command:
    {{docker}} \
    compose \
    exec \
    --user {{cargador_estatico_exec_user}} \
    {{cargador_estatico_service}} \
    {{command}}

#: Ejecuta una shell/consola/terminal dentro del contenedor
cargador_estatico-exec-shell:
    {{docker}} \
    compose \
    exec \
    -i -t \
    --user {{cargador_estatico_exec_user}} \
    {{cargador_estatico_service}} \
    bash


cargador_proxy-logs:
    {{docker}} \
    compose \
    logs \
    --follow \
    {{cargador_proxy_service}}

# Ejecutar comando dentro de contenedor
cargador_proxy-exec +command:
    {{docker}} \
    compose \
    exec \
    --user {{cargador_proxy_exec_user}} \
    {{cargador_proxy_service}} \
    {{command}}

#: Ejecuta una shell/consola/terminal dentro del contenedor
cargador_proxy-exec-shell:
    {{docker}} \
    compose \
    exec \
    -i -t \
    --user {{cargador_proxy_exec_user}} \
    {{cargador_proxy_service}} \
    bash


estadisticas-logs:
    {{docker}} \
    compose \
    logs \
    --follow \
    {{estadisticas_service}}

# Ejecutar comando dentro de contenedor
estadisticas-exec +command:
    {{docker}} \
    compose \
    exec \
    --user {{estadisticas_exec_user}} \
    {{estadisticas_service}} \
    {{command}}

#: Ejecuta una shell/consola/terminal dentro del contenedor
estadisticas-exec-shell:
    {{docker}} \
    compose \
    exec \
    -i -t \
    --user {{estadisticas_exec_user}} \
    {{estadisticas_service}} \
    bash

estadisticas-exec-script:
    MSYS_NO_PATHCONV=1 \
    {{docker}} \
    compose \
    exec \
    -i -t \
    --user {{estadisticas_exec_user}} \
    {{estadisticas_service}} \
    /bin/sh -c '/home/scripts/script.sh'


db-logs:
    {{docker}} \
    compose \
    -f docker-compose.yml -f docker-compose.{{app_env}}.yml \
    logs \
    --follow \
    {{db_service}}

db-exec +command:
    {{docker}} \
    compose \
    exec \
    --user {{db_exec_user}} \
    {{db_service}} \
    {{command}}

db-exec-shell:
    {{docker}} \
    compose \
    exec \
    -i -t \
    --user {{db_exec_user}} \
    {{db_service}} \
    bash


db-exec-client schema=db_schema:
    {{docker}} \
    compose \
    exec \
    -i -t \
    --user {{db_exec_user}} \
    {{db_service}} \
    sh -c 'exec {{db_exec_client_program}} -u"{{db_user}}" -p"{{db_pass}}" {{schema}}'

db-exec-query query schema=db_schema:
    {{docker}} \
    compose \
    exec \
    -T \
    --user {{db_exec_user}} \
    {{db_service}} \
    sh -c 'exec {{db_exec_client_program}} -u"{{db_user}}" -p"{{db_pass}}" {{schema}} -e"{{query}}"'

db-exec-script script schema=db_schema:
    {{docker}} \
    compose \
    exec \
    -T \
    --user {{db_exec_user}} \
    {{db_service}} \
    sh -c 'exec {{db_exec_client_program}} -u"{{db_user}}" -p"{{db_pass}}" {{schema}}' \
    < {{script}}

db-exec-dump-all-databases:
    {{docker}} \
    compose \
    exec \
    -T \
    --user {{db_exec_user}} \
    {{db_service}} \
    sh -c 'exec {{db_exec_dump_program}} -u"{{db_user}}" -p"{{db_pass}}" {{db_dump_options}} --all-databases' \
    > "{{db_dump_path}}/all-databases_dump_$(date +"%Y-%m-%d_%H-%M-%S").sql"

db-exec-dump-databases +databases=db_dump_schemas:
    {{docker}} \
    compose \
    exec \
    -T \
    --user {{db_exec_user}} \
    {{db_service}} \
    sh -c 'exec {{db_exec_dump_program}} -u"{{db_user}}" -p"{{db_pass}}" {{db_dump_options}} --databases {{databases}}' \
    > "{{db_dump_path}}/databases_dump_$(date +"%Y-%m-%d_%H-%M-%S").sql"


db-host-client schema=db_schema:
    {{db_host_client_program}} \
    -h'{{db_host}}' \
    -P'{{db_port}}' \
    -u'{{db_user}}' \
    -p'{{db_pass}}' \
    --skip-ssl \
    {{schema}}

db-host-query query schema=db_schema:
    {{db_host_client_program}} \
    -h'{{db_host}}' \
    -P'{{db_port}}' \
    -u'{{db_user}}' \
    -p'{{db_pass}}' \
    --skip-ssl \
    {{schema}} \
    -e"{{query}}"

db-host-script script schema=db_schema:
    {{db_host_client_program}} \
    -h'{{db_host}}' \
    -P'{{db_port}}' \
    -u'{{db_user}}' \
    -p'{{db_pass}}' \
    --skip-ssl \
    {{schema}} \
    < {{script}}

db-host-dump-all-databases:
    {{db_host_dump_program}} \
    -h'{{db_host}}' \
    -P'{{db_port}}' \
    -u'{{db_user}}' \
    -p'{{db_pass}}' \
    --skip-ssl \
    {{db_dump_options}} \
    --all-databases \
    > "{{db_dump_path}}/all-databases_dump_$(date +"%Y-%m-%d_%H-%M-%S").sql"

db-host-dump-databases +databases=db_dump_schemas:
    {{db_host_dump_program}} \
    -h'{{db_host}}' \
    -P'{{db_port}}' \
    -u'{{db_user}}' \
    -p'{{db_pass}}' \
    --skip-ssl \
    {{db_dump_options}} \
    --databases {{databases}} \
    > "{{db_dump_path}}/databases_dump_$(date +"%Y-%m-%d_%H-%M-%S").sql"


#: Cambiar a rama main
main:
    git checkout main
