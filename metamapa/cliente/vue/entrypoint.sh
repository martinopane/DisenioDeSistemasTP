#!/bin/sh
set -e

# Rellena un config.js accesible por la app (window.__APP_CONFIG__)
# Usa envsubst para reemplazar variables tipo ${API_URL} ${OAUTH_ISSUER} ${OAUTH_CLIENT_ID}, etc.

if [ -f /usr/share/nginx/html/config.js.template ]; then
  echo "Generating runtime config from template..."
  # exporta todas las variables que quieras exponer
  : "${API_URL:=/api}"
  : "${OAUTH_ISSUER:=}"
  : "${OAUTH_CLIENT_ID:=}"
  : "${OAUTH_SCOPE:=openid profile email}"
  : "${OAUTH_REDIRECT_URI:=/auth/callback}"
  export API_URL OAUTH_ISSUER OAUTH_CLIENT_ID OAUTH_SCOPE OAUTH_REDIRECT_URI

  /usr/bin/envsubst '\$API_URL \$OAUTH_ISSUER \$OAUTH_CLIENT_ID \$OAUTH_SCOPE \$OAUTH_REDIRECT_URI' \
    < /usr/share/nginx/html/config.js.template \
    > /usr/share/nginx/html/config.js
fi

exec nginx -g 'daemon off;'