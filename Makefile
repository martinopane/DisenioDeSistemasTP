# Variables de configuracion
app_env := dev

agregador_service := agregador
agregador_exec_user := root

cargador_dinamico_service := cargador_dinamico_1
cargador_dinamico_exec_user := root

cargador_estatico_service := cargador_estatico_1
cargador_estatico_exec_user := root

cargador_proxy_service := cargador_proxy_1
cargador_proxy_exec_user := root

estadisticas_service := estadisticas
estadisticas_exec_user := root

db_service := db_metamapa
db_exec_user := root

db_host := localhost
db_port := 3330
db_user := root
db_pass := foobarbaz
db_schema := agregador
db_dump_schemas := agregador estadisticas cargador_dinamico_1

db_host_client_program := mysql
db_exec_client_program := mariadb
db_host_dump_program := mysqldump
db_exec_dump_program := mariadb-dump
db_dump_options := --add-drop-database --add-drop-table --triggers --add-drop-trigger --routines --events
db_dump_path := ./db/dumps

docker := docker

command := bash
schema := agregador
script := ./db/scripts/init_db.sql
query := SELECT 1;
databases := $(db_dump_schemas)

.PHONY: default
#default:
#@awk -F: '/^[a-zA-Z0-9_-]+:/ {print $$1}' $(MAKEFILE_LIST) | grep -v '^default$$' | sort

# Construir las imagenes
.PHONY: build
build:
	$(docker) \
	compose \
	--progress plain \
	-f docker-compose.yml -f docker-compose.$(app_env).yml \
	build \
	--build-arg env=$(app_env)
#--no-cache agregador
#--no-cache

# Iniciar el backend
.PHONY: deploy
deploy:
	$(docker) \
	compose \
	--progress plain \
	-f docker-compose.yml -f docker-compose.$(app_env).yml \
	up \
	-d

# Detener el backend
.PHONY: down
down:
	$(docker) \
	compose \
	-f docker-compose.yml -f docker-compose.$(app_env).yml \
	down

# Reiniciar el backend
.PHONY: restart
restart: down deploy
# $(docker) compose -f docker-compose.yml -f docker-compose.$(app_env).yml restart

.PHONY: logs
logs:
	$(docker) \
	compose \
	logs \
	--follow


.PHONY: agregador-logs
agregador-logs:
	$(docker) \
	compose \
	logs \
	--follow \
	$(agregador_service)

# Ejecutar comando dentro de contenedor
.PHONY: agregador-exec
agregador-exec:
	$(docker) \
	compose \
	exec \
	--user $(agregador_exec_user) \
	$(agregador_service) \
	$(command)

#: Ejecuta una shell/consola/terminal dentro del contenedor
.PHONY: agregador-exec-shell
agregador-exec-shell:
	$(docker) \
	compose \
	exec \
	-i -t \
	--user $(agregador_exec_user) \
	$(agregador_service) \
	bash

.PHONY: agregador-exec-script
agregador-exec-script:
	$(docker) \
	compose \
	exec \
	-i -t \
	--user $(agregador_exec_user) \
	$(agregador_service) \
	/bin/sh -c '/home/scripts/script.sh'


.PHONY: cargador_dinamico-logs
cargador_dinamico-logs:
	$(docker) \
	compose \
	logs \
	--follow \
	$(cargador_dinamico_service)

# Ejecutar comando dentro de contenedor
.PHONY: cargador_dinamico-exec
cargador_dinamico-exec:
	$(docker) \
	compose \
	exec \
	--user $(cargador_estatico_exec_user) \
	$(cargador_dinamico_service) \
	$(comamand)

#: Ejecuta una shell/consola/terminal dentro del contenedor
.PHONY: cargador_dinamico-exec-shell
cargador_dinamico-exec-shell:
	$(docker) \
	compose \
	exec \
	-i -t \
	--user $(cargador_dinamico_exec_user) \
	$(cargador_dinamico_service) \
	bash


.PHONY: cargador_estatico-logs
cargador_estatico-logs:
	$(docker) \
	compose \
	logs \
	--follow \
	$(cargador_estatico_service)

# Ejecutar comando dentro de contenedor
.PHONY: cargador_estatico-exec
cargador_estatico-exec:
	$(docker) \
	compose \
	exec \
	--user $(cargador_estatico_exec_user) \
	$(cargador_estatico_service) \
	$(comamand)

#: Ejecuta una shell/consola/terminal dentro del contenedor
.PHONY: cargador_estatico-exec-shell
cargador_estatico-exec-shell:
	$(docker) \
	compose \
	exec \
	-i -t \
	--user $(cargador_estatico_exec_user) \
	$(cargador_estatico_service) \
	bash


.PHONY: estadisticas-logs
estadisticas-logs:
	$(docker) \
	compose \
	logs \
	--follow \
	$(estadisticas_service)

# Ejecutar comando dentro de contenedor
.PHONY: estadisticas-exec
estadisticas-exec:
	$(docker) \
	compose \
	exec \
	--user $(estadisticas_exec_user) \
	$(estadisticas_service) \
	$(command)

#: Ejecuta una shell/consola/terminal dentro del contenedor
.PHONY: estadisticas-exec-shell
estadisticas-exec-shell:
	$(docker) \
	compose \
	exec \
	-i -t \
	--user $(estadisticas_exec_user) \
	$(estadisticas_service) \
	bash

.PHONY: estadisticas-exec-script
estadisticas-exec-script:
	$(docker) \
	compose \
	exec \
	-i -t \
	--user $(estadisticas_exec_user) \
	$(estadisticas_service) \
	/bin/sh -c '/home/scripts/script.sh'


.PHONY: db-logs
db-logs:
	$(docker) \
	compose \
	-f docker-compose.yml -f docker-compose.$(app_env).yml \
	logs \
	--follow \
	$(db_service)

.PHONY: db-exec
db-exec:
	$(docker) \
	compose \
	exec \
	--user $(db_exec_user) \
	$(db_service) \
	$(command)

.PHONY: db-exec-shell
db-exec-shell:
	$(docker) \
	compose \
	exec \
	-i -t \
	--user $(db_exec_user) \
	$(db_service) \
	bash


.PHONY: db-exec-client
db-exec-client:
	$(docker) \
	compose \
	exec \
	-i -t \
	--user $(db_exec_user) \
	$(db_service) \
	sh -c 'exec $(db_exec_client_program) -u"$(db_user)" -p"$(db_pass)" $(schema)'

.PHONY: db-exec-query
db-exec-query:
	$(docker) \
	compose \
	exec \
	-T \
	--user $(db_exec_user) \
	$(db_service) \
	sh -c 'exec $(db_exec_client_program) -u"$(db_user)" -p"$(db_pass)" $(schema) -e"$(query)"'

.PHONY: db-exec-script
db-exec-script:
	$(docker) \
	compose \
	exec \
	-T \
	--user $(db_exec_user) \
	$(db_service) \
	sh -c 'exec $(db_exec_client_program) -u"$(db_user)" -p"$(db_pass)" $(schema)' \
	< $(script)

.PHONY: db-exec-dump-all-databases
db-exec-dump-all-databases:
	$(docker) \
	compose \
	exec \
	-T \
	--user $(db_exec_user) \
	$(db_service) \
	sh -c 'exec $(db_exec_dump_program) -u"$(db_user)" -p"$(db_pass)" $(db_dump_options) --all-databases' \
	> "$(db_dump_path)/all-databases_dump_$$(date +"%Y-%m-%d_%H-%M-%S").sql"

.PHONY: db-exec-dump-databases
db-exec-dump-databases:
	$(docker) \
	compose \
	exec \
	-T \
	--user $(db_exec_user) \
	$(db_service) \
	sh -c 'exec $(db_exec_dump_program) -u"$(db_user)" -p"$(db_pass)" $(db_dump_options) --databases $(databases)' \
	> "$(db_dump_path)/databases_dump_$$(date +"%Y-%m-%d_%H-%M-%S").sql"


.PHONY: db-host-client
db-host-client:
	$(db_host_client_program) \
	-h'$(db_host)' \
	-P'$(db_port)' \
	-u'$(db_user)' \
	-p'$(db_pass)' \
	--skip-ssl \
	$(schema)

.PHONY: db-host-query
db-host-query:
	$(db_host_client_program) \
	-h'$(db_host)' \
	-P'$(db_port)' \
	-u'$(db_user)' \
	-p'$(db_pass)' \
	--skip-ssl \
	$(schema) \
	-e"$(query)"

.PHONY: db-host-script
db-host-script:
	$(db_host_client_program) \
	-h'$(db_host)' \
	-P'$(db_port)' \
	-u'$(db_user)' \
	-p'$(db_pass)' \
	--skip-ssl \
	$(schema) \
	< $(script)

.PHONY:db-host-dump-all-databases
db-host-dump-all-databases:
	$(db_host_dump_program) \
	-h'$(db_host)' \
	-P'$(db_port)' \
	-u'$(db_user)' \
	-p'$(db_pass)' \
	--skip-ssl \
	$(db_dump_options) \
	--all-databases \
	> "$(db_dump_path)/all-databases_dump_$$(date +"%Y-%m-%d_%H-%M-%S").sql"

.PHONY: db-host-dump-databases
db-host-dump-databases:
	$(db_host_dump_program) \
	-h'$(db_host)' \
	-P'$(db_port)' \
	-u'$(db_user)' \
	-p'$(db_pass)' \
	--skip-ssl \
	$(db_dump_options) \
	--databases $(databases) \
	> "$(db_dump_path)/databases_dump_$$(date +"%Y-%m-%d_%H-%M-%S").sql"


#: Cambiar a rama main
.PHONY: main
main:
	git checkout main
