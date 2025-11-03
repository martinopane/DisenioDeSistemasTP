# Variables de configuracion
APP_ENV:=dev

AGREGADOR_SERVICE:=agregador
AGREGADOR_EXEC_USER:=root

CARGADOR_DINAMICO_SERVICE:=cargador_dinamico_1
CARGADOR_DINAMICO_EXEC_USER:=root

CARGADOR_ESTATICO_SERVICE:=cargador_estatico_1
CARGADOR_ESTATICO_EXEC_USER:=root

CARGADOR_PROXY_SERVICE:=cargador_proxy_1
CARGADOR_PROXY_EXEC_USER:=root

ESTADISTICAS_SERVICE:=estadisticas
ESTADISTICAS_EXEC_USER:=root

DB_SERVICE:=db_metamapa
DB_EXEC_USER:=root

DB_HOST:=localhost
DB_PORT:=3330
DB_USER:=root
DB_PASS:=foobarbaz
DB_SCHEMA:=agregador
DB_DUMP_SCHEMAS:=agregador estadisticas cargador_dinamico_1

DB_HOST_CLIENT_PROGRAM:=mysql
DB_EXEC_CLIENT_PROGRAM:=mariadb
DB_HOST_DUMP_PROGRAM:=mysqldump
DB_EXEC_DUMP_PROGRAM:=mariadb-dump
DB_DUMP_OPTIONS:=--add-drop-database --add-drop-table --triggers --add-drop-trigger --routines --events
DB_DUMP_PATH:=./db/dumps

DOCKER:=docker


COMMAND:=bash
SCHEMA:=agregador
SCRIPT:=./db/scripts/init_db.sql
QUERY:=SELECT 1;
DATABASES:=$(DB_DUMP_SCHEMAS)
SERVICES:=

NO_CACHE:=


##########################################################################################


.PHONY: default
#default:
#@awk -F: '/^[a-zA-Z0-9_-]+:/ {print $$1}' $(MAKEFILE_LIST) | grep -v '^default$$' | sort

# Construir las imagenes
.PHONY: build
build:
	$(DOCKER) \
	compose \
	--progress plain \
	-f docker-compose.yml -f docker-compose.$(APP_ENV).yml \
	build \
	$(if $(NO_CACHE),--no-cache,) \
	--build-arg env=$(APP_ENV) \
	$(SERVICES)

# Iniciar el backend
.PHONY: deploy
deploy:
	$(DOCKER) \
	compose \
	--progress plain \
	-f docker-compose.yml -f docker-compose.$(APP_ENV).yml \
	up \
	$(SERVICES) \
	-d

# Detener el backend
.PHONY: down
down:
	$(DOCKER) \
	compose \
	-f docker-compose.yml -f docker-compose.$(APP_ENV).yml \
	down \
	$(SERVICES)

# Reiniciar el backend
.PHONY: restart
restart:
	$(DOCKER) \
	compose \
	-f docker-compose.yml -f docker-compose.$(APP_ENV).yml \
	restart \
	$(SERVICES)

.PHONY: logs
logs:
	$(DOCKER) \
	compose \
	logs \
	$(SERVICES) \
	--follow


##########################################################################################


# Construir las imagenes
.PHONY: agregador-build
agregador-build:
	$(DOCKER) \
	compose \
	--progress plain \
	-f docker-compose.yml -f docker-compose.$(APP_ENV).yml \
	build \
	$(if $(NO_CACHE),--no-cache,) \
	--build-arg env=$(APP_ENV) \
	$(AGREGADOR_SERVICE)

# Iniciar el backend
.PHONY: agregador-deploy
agregador-deploy:
	$(DOCKER) \
	compose \
	--progress plain \
	-f docker-compose.yml -f docker-compose.$(APP_ENV).yml \
	up \
	$(AGREGADOR_SERVICE) \
	-d

# Detener el backend
.PHONY: agregador-down
agregador-down:
	$(DOCKER) \
	compose \
	-f docker-compose.yml -f docker-compose.$(APP_ENV).yml \
	down \
	$(AGREGADOR_SERVICE)

# Reiniciar el backend
.PHONY: agregador-restart
agregador-restart:
	$(DOCKER) \
	compose \
	-f docker-compose.yml -f docker-compose.$(APP_ENV).yml \
	restart \
	$(AGREGADOR_SERVICE)

.PHONY: agregador-logs
agregador-logs:
	$(DOCKER) \
	compose \
	logs \
	--follow \
	$(AGREGADOR_SERVICE)

# Ejecutar comando dentro de contenedor
.PHONY: agregador-exec
agregador-exec:
	$(DOCKER) \
	compose \
	exec \
	--user $(AGREGADOR_EXEC_USER) \
	$(AGREGADOR_SERVICE) \
	$(COMMAND)

#: Ejecuta una shell/consola/terminal dentro del contenedor
.PHONY: agregador-exec-shell
agregador-exec-shell:
	$(DOCKER) \
	compose \
	exec \
	-i -t \
	--user $(AGREGADOR_EXEC_USER) \
	$(AGREGADOR_SERVICE) \
	bash

.PHONY: agregador-exec-script
agregador-exec-script:
	$(DOCKER) \
	compose \
	exec \
	-i -t \
	--user $(AGREGADOR_EXEC_USER) \
	$(AGREGADOR_SERVICE) \
	/bin/sh -c '/home/scripts/script.sh'


##########################################################################################


# Construir las imagenes
.PHONY: cargador_dinamico-build
cargador_dinamico-build:
	$(DOCKER) \
	compose \
	--progress plain \
	-f docker-compose.yml -f docker-compose.$(APP_ENV).yml \
	build \
	$(if $(NO_CACHE),--no-cache,) \
	--build-arg env=$(APP_ENV) \
	$(CARGADOR_DINAMICO_SERVICE)

# Iniciar el backend
.PHONY: cargador_dinamico-deploy
cargador_dinamico-deploy:
	$(DOCKER) \
	compose \
	--progress plain \
	-f docker-compose.yml -f docker-compose.$(APP_ENV).yml \
	up \
	$(CARGADOR_DINAMICO_SERVICE) \
	-d

# Detener el backend
.PHONY: cargador_dinamico-down
cargador_dinamico-down:
	$(DOCKER) \
	compose \
	-f docker-compose.yml -f docker-compose.$(APP_ENV).yml \
	down \
	$(CARGADOR_DINAMICO_SERVICE)

# Reiniciar el backend
.PHONY: cargador_dinamico-restart
cargador_dinamico-restart:
	$(DOCKER) \
	compose \
	-f docker-compose.yml -f docker-compose.$(APP_ENV).yml \
	restart \
	$(CARGADOR_DINAMICO_SERVICE)

.PHONY: cargador_dinamico-logs
cargador_dinamico-logs:
	$(DOCKER) \
	compose \
	logs \
	--follow \
	$(CARGADOR_DINAMICO_SERVICE)

# Ejecutar comando dentro de contenedor
.PHONY: cargador_dinamico-exec
cargador_dinamico-exec:
	$(DOCKER) \
	compose \
	exec \
	--user $(CARGADOR_DINAMICO_EXEC_USER) \
	$(CARGADOR_DINAMICO_SERVICE) \
	$(comamand)

#: Ejecuta una shell/consola/terminal dentro del contenedor
.PHONY: cargador_dinamico-exec-shell
cargador_dinamico-exec-shell:
	$(DOCKER) \
	compose \
	exec \
	-i -t \
	--user $(CARGADOR_DINAMICO_EXEC_USER) \
	$(CARGADOR_DINAMICO_SERVICE) \
	bash


##########################################################################################


# Construir las imagenes
.PHONY: cargador_estatico-build
cargador_estatico-build:
	$(DOCKER) \
	compose \
	--progress plain \
	-f docker-compose.yml -f docker-compose.$(APP_ENV).yml \
	build \
	$(if $(NO_CACHE),--no-cache,) \
	--build-arg env=$(APP_ENV) \
	$(CARGADOR_ESTATICO_SERVICE)

# Iniciar el backend
.PHONY: cargador_estatico-deploy
cargador_estatico-deploy:
	$(DOCKER) \
	compose \
	--progress plain \
	-f docker-compose.yml -f docker-compose.$(APP_ENV).yml \
	up \
	$(CARGADOR_ESTATICO_SERVICE) \
	-d

# Detener el backend
.PHONY: cargador_estatico-down
cargador_estatico-down:
	$(DOCKER) \
	compose \
	-f docker-compose.yml -f docker-compose.$(APP_ENV).yml \
	down \
	$(CARGADOR_ESTATICO_SERVICE)

# Reiniciar el backend
.PHONY: cargador_estatico-restart
cargador_estatico-restart:
	$(DOCKER) \
	compose \
	-f docker-compose.yml -f docker-compose.$(APP_ENV).yml \
	restart \
	$(CARGADOR_ESTATICO_SERVICE)

.PHONY: cargador_estatico-logs
cargador_estatico-logs:
	$(DOCKER) \
	compose \
	logs \
	--follow \
	$(CARGADOR_ESTATICO_SERVICE)

# Ejecutar comando dentro de contenedor
.PHONY: cargador_estatico-exec
cargador_estatico-exec:
	$(DOCKER) \
	compose \
	exec \
	--user $(CARGADOR_ESTATICO_EXEC_USER) \
	$(CARGADOR_ESTATICO_SERVICE) \
	$(comamand)

#: Ejecuta una shell/consola/terminal dentro del contenedor
.PHONY: cargador_estatico-exec-shell
cargador_estatico-exec-shell:
	$(DOCKER) \
	compose \
	exec \
	-i -t \
	--user $(CARGADOR_ESTATICO_EXEC_USER) \
	$(CARGADOR_ESTATICO_SERVICE) \
	bash


##########################################################################################


# Construir las imagenes
.PHONY: cargador_proxy-build
cargador_proxy-build:
	$(DOCKER) \
	compose \
	--progress plain \
	-f docker-compose.yml -f docker-compose.$(APP_ENV).yml \
	build \
	$(if $(NO_CACHE),--no-cache,) \
	--build-arg env=$(APP_ENV) \
	$(CARGADOR_PROXY_SERVICE)

# Iniciar el backend
.PHONY: cargador_proxy-deploy
cargador_proxy-deploy:
	$(DOCKER) \
	compose \
	--progress plain \
	-f docker-compose.yml -f docker-compose.$(APP_ENV).yml \
	up \
	$(CARGADOR_PROXY_SERVICE) \
	-d

# Detener el backend
.PHONY: cargador_proxy-down
cargador_proxy-down:
	$(DOCKER) \
	compose \
	-f docker-compose.yml -f docker-compose.$(APP_ENV).yml \
	down \
	$(CARGADOR_PROXY_SERVICE)

# Reiniciar el backend
.PHONY: cargador_proxy-restart
cargador_proxy-restart:
	$(DOCKER) \
	compose \
	-f docker-compose.yml -f docker-compose.$(APP_ENV).yml \
	restart \
	$(CARGADOR_PROXY_SERVICE)

.PHONY: cargador_proxy-logs
cargador_proxy-logs:
	$(DOCKER) \
	compose \
	logs \
	--follow \
	$(CARGADOR_PROXY_SERVICE)

# Ejecutar comando dentro de contenedor
.PHONY: cargador_proxy-exec
cargador_proxy-exec:
	$(DOCKER) \
	compose \
	exec \
	--user $(CARGADOR_PROXY_EXEC_USER) \
	$(CARGADOR_PROXY_SERVICE) \
	$(comamand)

#: Ejecuta una shell/consola/terminal dentro del contenedor
.PHONY: cargador_proxy-exec-shell
cargador_proxy-exec-shell:
	$(DOCKER) \
	compose \
	exec \
	-i -t \
	--user $(CARGADOR_PROXY_EXEC_USER) \
	$(CARGADOR_PROXY_SERVICE) \
	bash


##########################################################################################


# Construir las imagenes
.PHONY: estadisticas-build
estadisticas-build:
	$(DOCKER) \
	compose \
	--progress plain \
	-f docker-compose.yml -f docker-compose.$(APP_ENV).yml \
	build \
	$(if $(NO_CACHE),--no-cache,) \
	--build-arg env=$(APP_ENV) \
	$(ESTADISTICAS_SERVICE)

# Iniciar el backend
.PHONY: estadisticas-deploy
estadisticas-deploy:
	$(DOCKER) \
	compose \
	--progress plain \
	-f docker-compose.yml -f docker-compose.$(APP_ENV).yml \
	up \
	$(ESTADISTICAS_SERVICE) \
	-d

# Detener el backend
.PHONY: estadisticas-down
estadisticas-down:
	$(DOCKER) \
	compose \
	-f docker-compose.yml -f docker-compose.$(APP_ENV).yml \
	down \
	$(ESTADISTICAS_SERVICE)

# Reiniciar el backend
.PHONY: estadisticas-restart
estadisticas-restart:
	$(DOCKER) \
	compose \
	-f docker-compose.yml -f docker-compose.$(APP_ENV).yml \
	restart \
	$(ESTADISTICAS_SERVICE)

.PHONY: estadisticas-logs
estadisticas-logs:
	$(DOCKER) \
	compose \
	logs \
	--follow \
	$(ESTADISTICAS_SERVICE)

# Ejecutar comando dentro de contenedor
.PHONY: estadisticas-exec
estadisticas-exec:
	$(DOCKER) \
	compose \
	exec \
	--user $(ESTADISTICAS_EXEC_USER) \
	$(ESTADISTICAS_SERVICE) \
	$(COMMAND)

#: Ejecuta una shell/consola/terminal dentro del contenedor
.PHONY: estadisticas-exec-shell
estadisticas-exec-shell:
	$(DOCKER) \
	compose \
	exec \
	-i -t \
	--user $(ESTADISTICAS_EXEC_USER) \
	$(ESTADISTICAS_SERVICE) \
	bash

.PHONY: estadisticas-exec-script
estadisticas-exec-script:
	$(DOCKER) \
	compose \
	exec \
	-i -t \
	--user $(ESTADISTICAS_EXEC_USER) \
	$(ESTADISTICAS_SERVICE) \
	/bin/sh -c '/home/scripts/script.sh'


##########################################################################################


# Iniciar el backend
.PHONY: db-deploy
db-deploy:
	$(DOCKER) \
	compose \
	--progress plain \
	-f docker-compose.yml -f docker-compose.$(APP_ENV).yml \
	up \
	$(DB_SERVICE) \
	-d

# Detener el backend
.PHONY: db-down
db-down:
	$(DOCKER) \
	compose \
	-f docker-compose.yml -f docker-compose.$(APP_ENV).yml \
	down \
	$(DB_SERVICE)

# Reiniciar el backend
.PHONY: db-restart
db-restart:
	$(DOCKER) \
	compose \
	-f docker-compose.yml -f docker-compose.$(APP_ENV).yml \
	restart \
	$(DB_SERVICE)

.PHONY: db-logs
db-logs:
	$(DOCKER) \
	compose \
	-f docker-compose.yml -f docker-compose.$(APP_ENV).yml \
	logs \
	--follow \
	$(DB_SERVICE)

.PHONY: db-exec
db-exec:
	$(DOCKER) \
	compose \
	exec \
	--user $(DB_EXEC_USER) \
	$(DB_SERVICE) \
	$(COMMAND)

.PHONY: db-exec-shell
db-exec-shell:
	$(DOCKER) \
	compose \
	exec \
	-i -t \
	--user $(DB_EXEC_USER) \
	$(DB_SERVICE) \
	bash


.PHONY: db-exec-client
db-exec-client:
	$(DOCKER) \
	compose \
	exec \
	-i -t \
	--user $(DB_EXEC_USER) \
	$(DB_SERVICE) \
	sh -c 'exec $(DB_EXEC_CLIENT_PROGRAM) -u"$(DB_USER)" -p"$(DB_PASS)" $(SCHEMA)'

.PHONY: db-exec-query
db-exec-query:
	$(DOCKER) \
	compose \
	exec \
	-T \
	--user $(DB_EXEC_USER) \
	$(DB_SERVICE) \
	sh -c 'exec $(DB_EXEC_CLIENT_PROGRAM) -u"$(DB_USER)" -p"$(DB_PASS)" $(SCHEMA) -e"$(QUERY)"'

.PHONY: db-exec-script
db-exec-script:
	$(DOCKER) \
	compose \
	exec \
	-T \
	--user $(DB_EXEC_USER) \
	$(DB_SERVICE) \
	sh -c 'exec $(DB_EXEC_CLIENT_PROGRAM) -u"$(DB_USER)" -p"$(DB_PASS)" $(SCHEMA)' \
	< $(SCRIPT)

.PHONY: db-exec-dump-all-databases
db-exec-dump-all-databases:
	$(DOCKER) \
	compose \
	exec \
	-T \
	--user $(DB_EXEC_USER) \
	$(DB_SERVICE) \
	sh -c 'exec $(DB_EXEC_DUMP_PROGRAM) -u"$(DB_USER)" -p"$(DB_PASS)" $(DB_DUMP_OPTIONS) --all-databases' \
	> "$(DB_DUMP_PATH)/all-databases_dump_$$(date +"%Y-%m-%d_%H-%M-%S").sql"

.PHONY: db-exec-dump-databases
db-exec-dump-databases:
	$(DOCKER) \
	compose \
	exec \
	-T \
	--user $(DB_EXEC_USER) \
	$(DB_SERVICE) \
	sh -c 'exec $(DB_EXEC_DUMP_PROGRAM) -u"$(DB_USER)" -p"$(DB_PASS)" $(DB_DUMP_OPTIONS) --databases $(DATABASES)' \
	> "$(DB_DUMP_PATH)/databases_dump_$$(date +"%Y-%m-%d_%H-%M-%S").sql"


.PHONY: db-host-client
db-host-client:
	$(DB_HOST_CLIENT_PROGRAM) \
	-h'$(DB_HOST)' \
	-P'$(DB_PORT)' \
	-u'$(DB_USER)' \
	-p'$(DB_PASS)' \
	--skip-ssl \
	$(SCHEMA)

.PHONY: db-host-query
db-host-query:
	$(DB_HOST_CLIENT_PROGRAM) \
	-h'$(DB_HOST)' \
	-P'$(DB_PORT)' \
	-u'$(DB_USER)' \
	-p'$(DB_PASS)' \
	--skip-ssl \
	$(SCHEMA) \
	-e"$(QUERY)"

.PHONY: db-host-script
db-host-script:
	$(DB_HOST_CLIENT_PROGRAM) \
	-h'$(DB_HOST)' \
	-P'$(DB_PORT)' \
	-u'$(DB_USER)' \
	-p'$(DB_PASS)' \
	--skip-ssl \
	$(SCHEMA) \
	< $(SCRIPT)

.PHONY:db-host-dump-all-databases
db-host-dump-all-databases:
	$(DB_HOST_DUMP_PROGRAM) \
	-h'$(DB_HOST)' \
	-P'$(DB_PORT)' \
	-u'$(DB_USER)' \
	-p'$(DB_PASS)' \
	--skip-ssl \
	$(DB_DUMP_OPTIONS) \
	--all-databases \
	> "$(DB_DUMP_PATH)/all-databases_dump_$$(date +"%Y-%m-%d_%H-%M-%S").sql"

.PHONY: db-host-dump-databases
db-host-dump-databases:
	$(DB_HOST_DUMP_PROGRAM) \
	-h'$(DB_HOST)' \
	-P'$(DB_PORT)' \
	-u'$(DB_USER)' \
	-p'$(DB_PASS)' \
	--skip-ssl \
	$(DB_DUMP_OPTIONS) \
	--databases $(DATABASES) \
	> "$(DB_DUMP_PATH)/databases_dump_$$(date +"%Y-%m-%d_%H-%M-%S").sql"


##########################################################################################


#: Cambiar a rama main
.PHONY: main
main:
	git checkout main
