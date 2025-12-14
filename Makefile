# Variables de configuracion

TRAEFIK_CERT_DIR:=traefik/certs/metamapa/metamapa.com

define TRAEFIK_EXT
'authorityKeyIdentifier=keyid,issuer' \
'basicConstraints=CA:FALSE' \
'keyUsage = digitalSignature, nonRepudiation, keyEncipherment, dataEncipherment' \
'subjectAltName = @alt_names' \
'' \
'[alt_names]' \
'DNS.1 = metamapa.com' \
'DNS.2 = *.metamapa.com'
endef

define HOSTS
'$(1) metamapa-dev.com' \
'$(1) traefik-dev.metamapa.com' \
'$(1) cliente-dev.metamapa.com' \
'$(1) agregador-dev.metamapa.com' \
'$(1) publica-dev.metamapa.com' \
'$(1) administrativa-dev.metamapa.com' \
'$(1) estadisticas-dev.metamapa.com' \
'$(1) cargador_dinamico_1-dev.metamapa.com' \
'$(1) cargador_estatico_1-dev.metamapa.com' \
'$(1) cargador_proxy_1-dev.metamapa.com' \
'$(1) keycloak-dev.metamapa.com' \
'$(1) grafana-dev.metamapa.com' \
'$(1) loki-dev.metamapa.com' \
'$(1) prometheus-dev.metamapa.com' \
'$(1) cadvisor-dev.metamapa.com' \
'$(1) influxdb-dev.metamapa.com' \
'$(1) mailpit-dev.metamapa.com' \
'$(1) whoami-dev.metamapa.com'
endef


KEYCLOAK_CERT_DIR:=keycloak/certs/metamapa/metamapa.com


APP_ENV:=dev

CLIENTE_SERVICE:=cliente
CLIENTE_EXEC_USER:=root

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
DB_DUMP_PATH:=db/dumps

KC_DB_SERVICE:=db_keycloak
KC_DB_EXEC_USER:=root

KC_DB_HOST:=localhost
KC_DB_PORT:=5433
KC_DB_USER:=keycloak
KC_DB_PASS:=asd123
KC_DB_SCHEMA:=keycloak
KC_DB_DUMP_SCHEMAS:=keycloak

KC_DB_HOST_CLIENT_PROGRAM:=psql
KC_DB_EXEC_CLIENT_PROGRAM:=psql
KC_DB_HOST_DUMP_PROGRAM:=pg_dump
KC_DB_EXEC_DUMP_PROGRAM:=pg_dump
KC_DB_DUMP_OPTIONS:=
KC_DB_DUMP_PATH:=keycloak/db/dumps

DOCKER:=docker


COMMAND:=bash
DB_DATABASE:=$(DB_SCHEMA)
DB_DUMP_DATABASES:=$(DB_DUMP_SCHEMAS)
DB_SCRIPT:=db/scripts/init_db.sql
DB_QUERY:=SELECT 1;
KC_DB_DUMP_DATABASES:=$(KC_DB_DUMP_SCHEMAS)
SERVICES:=

NO_CACHE:=


##########################################################################################


.PHONY: default
#default:
#@awk -F: '/^[a-zA-Z0-9_-]+:/ {print $$1}' $(MAKEFILE_LIST) | grep -v '^default$$' | sort


##########################################################################################

.PHONY: install-windows-hosts
install-windows-hosts:
	@printf 'Agrega las siguientes entradas al archivo hosts %s:\n' '[Windows: C:\Windows\System32\drivers\etc\hosts] || [Cygwin: /c/Windows/System32/drivers/etc/hosts] || [Linux: /etc/hosts]' ;
	@printf '%s\n' $(call HOSTS,127.0.0.1) ;

.PHONY: install-linux-hosts
install-linux-hosts:
	@printf 'Agrega las siguientes entradas al archivo hosts %s:\n' '[Linux: /etc/hosts]' ;
	@printf '%s\n' $(call HOSTS,172.18.2.2) ;

# Instalar los certificados necesarios para que traefik funcione
# 1. Creamos la carpeta de los certificados
# 2. Cambiamos de directorio a la carpeta de los certificados
# 3. Le damos permisos
# 4. Crear la clave privada de tu CA
# 5. Crear el certificado raíz (CA)
# 6. Crear clave privada para el dominio
# 7. Crear el CSR (solicitud de firma)}
# 8. Crear archivo de configuración de extensiones (SAN)
# 9. Firmar el certificado con tu CA
.PHONY: install-traefik-certs
install-traefik-certs:
	rm -rf $(TRAEFIK_CERT_DIR) ; \
	mkdir -p $(TRAEFIK_CERT_DIR) ; \
	cd $(TRAEFIK_CERT_DIR) ; \
	chmod 777 -R . ; \
	openssl genrsa -out rootCA.key 2048 ; \
	MSYS_NO_PATHCONV=1 openssl req -x509 -new -nodes -key rootCA.key -sha256 -days 1825 -out rootCA.pem -subj "/C=AR/ST=CABA/L=Buenos Aires/O=UTN/CN=FRBA Local Root CA" ; \
	openssl genrsa -out metamapa.com.key 2048 ; \
	MSYS_NO_PATHCONV=1 openssl req -new -key metamapa.com.key -out metamapa.com.csr -subj "/C=AR/ST=CABA/L=Buenos Aires/O=UTN/CN=metamapa.com" ; \
	printf '%s\n' $(TRAEFIK_EXT) > metamapa.ext ; \
	openssl x509 -req -in metamapa.com.csr -CA rootCA.pem -CAkey rootCA.key -CAcreateserial -out metamapa.com.crt -days 825 -sha256 -extfile metamapa.ext ;

# con sudo
.PHONY: update-ca-certificates
update-ca-certificates:
	cp $(TRAEFIK_CERT_DIR)/rootCA.pem /usr/local/share/ca-certificates/metamapa.com.crt ; \
	chmod -x /usr/local/share/ca-certificates/metamapa.com.crt ; \
	update-ca-certificates

#sudo apt install libnss3-tools
# sin sudo (sin usuario root, usar con el usuario normal)
.PHONY: certutil
certutil:
	for CERTDB in $$(find ~/ -name "cert8.db" 2>/dev/null) ; do \
		CERTDIR=$$(dirname $${CERTDB}) ; \
		printf "%s\n" "$${CERTDB}" ; \
		certutil -d dbm:$${CERTDIR} -A -t "TCu,Cu,Tu" -n metamapa.com -i /usr/local/share/ca-certificates/metamapa.com.crt || true ; \
	done ;
	for CERTDB in $$(find ~/ -name "cert9.db" 2>/dev/null) ; do \
		CERTDIR=$$(dirname $${CERTDB}) ; \
		printf "%s\n" "$${CERTDB}" ; \
		certutil -d sql:$${CERTDIR} -A -t "TCu,Cu,Tu" -n metamapa.com -i /usr/local/share/ca-certificates/metamapa.com.crt || true ; \
	done ;
	printf "%s\n" "Certificado instalado en los almacenes de certificados de usuario." ;

#mkdir -p /etc/ssl/metamapa.com ;
#cd /etc/ssl ;
#chmod 777 -R . ;
#The certificate is at "./metamapa.com+1.pem" and the key at "./metamapa.com+1-key.pem"
.PHONY: mkcert
mkcert:
	rm -rf $(TRAEFIK_CERT_DIR) ; \
	mkdir -p $(TRAEFIK_CERT_DIR) ; \
	cd $(TRAEFIK_CERT_DIR) ; \
	chmod 777 -R . ; \
	mkcert -install ; \
	mkcert -cert-file metamapa.com.crt -key-file metamapa.com.key metamapa.com "*.metamapa.com" ; \
	cp metamapa.com.crt rootCA.pem ;

# Crear certificados autofirmados para proxy reverso
.PHONY: install-keycloak-certs
install-keycloak-certs:
	mkdir -p $(KEYCLOAK_CERT_DIR)
	keytool -genkey -alias 127.0.0.1 -keyalg RSA -keypass asd123 -storepass asd123 -keystore $(KEYCLOAK_CERT_DIR)/keystore.jks
	keytool -export -alias 127.0.0.1 -storepass asd123 -file $(KEYCLOAK_CERT_DIR)/server.cer -keystore $(KEYCLOAK_CERT_DIR)/keystore.jks
	keytool -import -v -trustcacerts -alias 127.0.0.1 -file $(KEYCLOAK_CERT_DIR)/server.cer -keystore $(KEYCLOAK_CERT_DIR)/cert.jks -keypass asd123 -storepass asd123

.PHONY: configure-docker-daemon
configure-docker-daemon:
	@printf 'Agrega la siguiente configuracion al daemon de Docker %s:\n' '[Docker Desktop: Settings > Docker Engine] || [Linux: /etc/docker/daemon.json]' ;
	@printf '%s\n' '' '{' '  "metrics-addr": "127.0.0.1:9323"' '}' '' ;
	@printf 'Guarda la configuracion.\n'
	@printf 'Reinicia el daemon de Docker para aplicar los cambios [Debian/Ubuntu: sudo systemctl restart docker].\n' ;

##########################################################################################




# Construir las imagenes
.PHONY: build
build:
	$(DOCKER) \
	compose \
	--progress plain \
	-f docker-compose.yml -f docker-compose.$(APP_ENV).yml \
	build \
	$(if $(NO_CACHE),--no-cache,) \
	--build-arg app_env=$(APP_ENV) \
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
.PHONY: cliente-build
cliente-build:
	$(DOCKER) \
	compose \
	--progress plain \
	-f docker-compose.yml -f docker-compose.$(APP_ENV).yml \
	build \
	$(if $(NO_CACHE),--no-cache,) \
	--build-arg app_env=$(APP_ENV) \
	$(CLIENTE_SERVICE)

# Iniciar el backend
.PHONY: cliente-deploy
cliente-deploy:
	$(DOCKER) \
	compose \
	--progress plain \
	-f docker-compose.yml -f docker-compose.$(APP_ENV).yml \
	up \
	$(CLIENTE_SERVICE) \
	-d

# Detener el backend
.PHONY: cliente-down
cliente-down:
	$(DOCKER) \
	compose \
	-f docker-compose.yml -f docker-compose.$(APP_ENV).yml \
	down \
	$(CLIENTE_SERVICE)

# Reiniciar el backend
.PHONY: cliente-restart
cliente-restart:
	$(DOCKER) \
	compose \
	-f docker-compose.yml -f docker-compose.$(APP_ENV).yml \
	restart \
	$(CLIENTE_SERVICE)

.PHONY: cliente-logs
cliente-logs:
	$(DOCKER) \
	compose \
	logs \
	--follow \
	$(CLIENTE_SERVICE)

# Ejecutar comando dentro de contenedor
.PHONY: cliente-exec
cliente-exec:
	$(DOCKER) \
	compose \
	exec \
	--user $(CLIENTE_EXEC_USER) \
	$(CLIENTE_SERVICE) \
	$(COMMAND)

#: Ejecuta una shell/consola/terminal dentro del contenedor
.PHONY: cliente-exec-shell
cliente-exec-shell:
	$(DOCKER) \
	compose \
	exec \
	-i -t \
	--user $(CLIENTE_EXEC_USER) \
	$(CLIENTE_SERVICE) \
	sh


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
	--build-arg app_env=$(APP_ENV) \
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
	--build-arg app_env=$(APP_ENV) \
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
	--build-arg app_env=$(APP_ENV) \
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
	--build-arg app_env=$(APP_ENV) \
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
	--build-arg app_env=$(APP_ENV) \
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
	sh -c 'exec $(DB_EXEC_CLIENT_PROGRAM) -u"$(DB_USER)" -p"$(DB_PASS)" $(DB_DATABASE)'

.PHONY: db-exec-query
db-exec-query:
	$(DOCKER) \
	compose \
	exec \
	-T \
	--user $(DB_EXEC_USER) \
	$(DB_SERVICE) \
	sh -c 'exec $(DB_EXEC_CLIENT_PROGRAM) -u"$(DB_USER)" -p"$(DB_PASS)" $(DB_DATABASE) -e"$(DB_QUERY)"'

.PHONY: db-exec-script
db-exec-script:
	$(DOCKER) \
	compose \
	exec \
	-T \
	--user $(DB_EXEC_USER) \
	$(DB_SERVICE) \
	sh -c 'exec $(DB_EXEC_CLIENT_PROGRAM) -u"$(DB_USER)" -p"$(DB_PASS)" $(DB_DATABASE)' \
	< $(DB_SCRIPT)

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
	sh -c 'exec $(DB_EXEC_DUMP_PROGRAM) -u"$(DB_USER)" -p"$(DB_PASS)" $(DB_DUMP_OPTIONS) --databases $(DB_DUMP_DATABASES)' \
	> "$(DB_DUMP_PATH)/databases_dump_$$(date +"%Y-%m-%d_%H-%M-%S").sql"


.PHONY: db-host-client
db-host-client:
	$(DB_HOST_CLIENT_PROGRAM) \
	-h'$(DB_HOST)' \
	-P'$(DB_PORT)' \
	-u'$(DB_USER)' \
	-p'$(DB_PASS)' \
	--skip-ssl \
	$(DB_DATABASE)

.PHONY: db-host-query
db-host-query:
	$(DB_HOST_CLIENT_PROGRAM) \
	-h'$(DB_HOST)' \
	-P'$(DB_PORT)' \
	-u'$(DB_USER)' \
	-p'$(DB_PASS)' \
	--skip-ssl \
	$(DB_DATABASE) \
	-e"$(DB_QUERY)"

.PHONY: db-host-script
db-host-script:
	$(DB_HOST_CLIENT_PROGRAM) \
	-h'$(DB_HOST)' \
	-P'$(DB_PORT)' \
	-u'$(DB_USER)' \
	-p'$(DB_PASS)' \
	--skip-ssl \
	$(DB_DATABASE) \
	< $(DB_SCRIPT)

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
	--databases $(DB_DUMP_DATABASES) \
	> "$(DB_DUMP_PATH)/databases_dump_$$(date +"%Y-%m-%d_%H-%M-%S").sql"


##########################################################################################


.PHONY: kc_db-exec-dump-databases
kc_db-exec-dump-databases:
	$(DOCKER) \
	compose \
	exec \
	-T \
	--user $(KC_DB_EXEC_USER) \
	$(KC_DB_SERVICE) \
	sh -c 'exec $(KC_DB_EXEC_DUMP_PROGRAM) $(KC_DB_DUMP_OPTIONS) $(KC_DB_DUMP_DATABASES)' \
	> "$(KC_DB_DUMP_PATH)/databases_dump_$$(date +"%Y-%m-%d_%H-%M-%S").sql"


##########################################################################################


#: Cambiar a rama main
.PHONY: main
main:
	git checkout main
