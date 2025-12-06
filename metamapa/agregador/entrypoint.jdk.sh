#!/bin/bash
#set -e

/usr/local/bin/mvn-entrypoint.sh mvn verify clean --fail-never \
  #-DskipTests \
  #-Dapp.env="$APP_ENV" \
  #-Dapp.debug="$APP_DEBUG" \
  #-Dlogback.configurationFile=logback.xml \
  #-Duser.timezone=America/Argentina/Buenos_Aires \
  #-Dfile.encoding=UTF-8 \
  #-Dsun.jnu.encoding=UTF-8 \
  #-Dhttps.protocols=TLSv1.2,TLSv1.1,TLSv1 \
  #-Djdk.tls.client.protocols=TLSv1.2,TLSv1.1,TLSv1 \
  #-Djdk.http.auth.tunneling.disabledSchemes="" \
  #-Djdk.http.auth.proxying.disabledSchemes="" \
  #-Dmaven.wagon.http.ssl.insecure=true \
  #-Dmaven.wagon.http.ssl.allowall=true \
  #-Dmaven.wagon.http.ssl.ignore.validity.dates=true
#--fail-at-end
#--log-file /tmp/mvn.log
#--no-transfer-progress
#--debug
#--batch-mode

/usr/local/bin/mvn-entrypoint.sh mvn package

#!/bin/sh
# Mismo flag aquí
java -Djava.security.egd=file:/dev/./urandom -jar /opt/app/target/agregador-1.0.jar

ls -la /app/target/