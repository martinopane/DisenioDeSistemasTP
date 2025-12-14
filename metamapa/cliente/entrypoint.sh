#!/bin/sh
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

mkdir -p /var/log/metamapa/cliente/
touch /var/log/metamapa/cliente/cliente.log
chown -R root:root /var/log/metamapa/cliente/

# Logs al stdout de Docker para monitoreo
tail -F /var/log/metamapa/cliente/cliente.log | stdbuf -oL sed 's?^?[cliente] ?' >> /proc/1/fd/1 2>&1 &

# Guarda las variables de entorno
env >> /etc/environment

cp -rf /home/usr/share/nginx/html/ /usr/share/nginx/
#rm -rf /home/usr/share/nginx/html/

# Genera el nginx.conf final a partir de la plantilla, reemplazando las variables de entorno necesarias
if [ -f /home/nginx.conf.template ]; then
    echo "Generating /etc/nginx/conf.d/default.conf from /home/nginx.conf.template"

    envsubst \
    ' \
    ${AGREGADOR_PUBLIC_API_URL} \
    ${CARGADOR_DINAMICO_1_API_URL} \
    ' \
        < /home/nginx.conf.template \
        > /etc/nginx/conf.d/default.conf
fi

# Rellena un config.js accesible por la app (window.__APP_CONFIG__)
# Usa envsubst para reemplazar variables tipo ${API_URL} ${OAUTH_ISSUER} ${OAUTH_CLIENT_ID}, etc.
if [ -f /home/config.js.template ]; then
    echo "Generating /usr/share/nginx/html/config.js from /home/config.js.template"

    # Define valores por defecto si no están definidos
    : "${API_URL:=/api}"
    : "${OAUTH_ISSUER:=}"
    : "${OAUTH_CLIENT_ID:=}"
    : "${OAUTH_SCOPE:=openid profile email}"
    : "${OAUTH_REDIRECT_URI:=/auth/callback}"
    export API_URL OAUTH_ISSUER OAUTH_CLIENT_ID OAUTH_SCOPE OAUTH_REDIRECT_URI

    /usr/bin/envsubst \
        ' \
        \${API_URL} \
        \${OAUTH_ISSUER} \
        \${OAUTH_CLIENT_ID} \
        \${OAUTH_SCOPE} \
        \${OAUTH_REDIRECT_URI} \
        \${AGREGADOR_PUBLIC_API_URL} \
        \${AGREGADOR_ADMIN_API_URL} \
        \${CARGADOR_DINAMICO_1_API_URL} \
        \${STATISTICS_API_URL} \
        \${STATIC_API_URL} \
        ' \
        < /home/config.js.template \
        > /usr/share/nginx/html/config.js
fi

exec nginx -g 'daemon off;'