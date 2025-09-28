# Variables
service := metamapa
environment := dev
docker := docker

.PHONY: default build deploy down restart logs bash

#default:
#@awk -F: '/^[a-zA-Z0-9_-]+:/ {print $$1}' $(MAKEFILE_LIST) | grep -v '^default$$' | sort

# Construir las imagenes
build:
	$(docker) \
	compose \
	--progress plain \
	-f docker-compose.yml -f docker-compose.$(environment).yml \
	build \
	--build-arg env=$(environment) \
	--build-arg debug=0
#--no-cache

# Iniciar el backend
deploy:
	$(docker) \
	compose \
	--progress plain \
	-f docker-compose.yml -f docker-compose.$(environment).yml \
	up -d

# Detener el backend
down:
	$(docker) \
	compose \
	-f docker-compose.yml -f docker-compose.$(environment).yml \
	down

# Reiniciar el backend
restart: down deploy
# {{docker}} compose -f docker-compose.yml -f docker-compose.{{environment}}.yml restart

logs:
	$(docker) \
	compose \
	logs \
	--follow

# Ejecuta bash dentro del contenedor
bash:
	$(docker) \
	compose \
	exec \
	-it \
	$(service) \
	bash
