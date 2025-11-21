FROM debian:13-slim AS micro-build

# Evitar prompts interactivos
ENV DEBIAN_FRONTEND=noninteractive

RUN groupadd -r keycloak && \
    useradd -r -g keycloak -d /nonexistent -s /usr/sbin/nologin keycloak

RUN apt-get update && \
    apt-get install -y --no-install-recommends \
        ca-certificates \
        curl \
        unzip \
        openjdk-21-jre-headless \
        dos2unix \
    && rm -rf /var/lib/apt/lists/*

# Copiar tu certificado personalizado
#COPY mycertificate.crt /usr/local/share/ca-certificates/mycertificate.crt
RUN update-ca-certificates

FROM micro-build AS builder

#COPY --from=micro-build /mnt/rootfs /

#COPY --from=micro-build /etc/pki /etc/pki

# Elegí la versión que quieras
ENV KC_VERSION=26.4.5

RUN curl -L -o /tmp/keycloak.zip \
      https://github.com/keycloak/keycloak/releases/download/${KC_VERSION}/keycloak-${KC_VERSION}.zip \
    && unzip /tmp/keycloak.zip -d /opt \
    && mv /opt/keycloak-* /opt/keycloak \
    && rm /tmp/keycloak.zip

# A RUN curl instruction in your Containerfile can be replaced with ADD, since that instruction natively supports remote URLs.
#ADD https://example.com/mycertificate.crt /etc/pki/ca-trust/source/anchors/mycertificate.crt

# Add the provider JAR file to the providers directory
#ADD --chown=keycloak:keycloak --chmod=644 <MY_PROVIDER_JAR_URL> /opt/keycloak/providers/myprovider.jar

# Enable health and metrics support
ENV KC_HEALTH_ENABLED=true
ENV KC_METRICS_ENABLED=true

# Configure a database vendor
ENV KC_DB=postgres

ENV KC_FEATURES="docker,scripts,preview,token-exchange"

ENV KC_HTTP_RELATIVE_PATH=/

ENV KC_HEALTH_ENABLED=false

##ENV KC_HTTP_MANAGEMENT_HEALTH_ENABLED=true
ENV KC_HTTP_MANAGEMENT_RELATIVE_PATH="/"

ENV KC_METRICS_ENABLED=false

ENV KC_TRACING_ENABLED=false

##ENV KC_EVENT_METRICS_USER_ENABLED=false

WORKDIR /opt/keycloak
# for demonstration purposes only, please make sure to use proper certificates in production instead
#RUN keytool -genkeypair -storepass password -storetype PKCS12 -keyalg RSA -keysize 2048 -dname "CN=server" -alias server -ext "SAN:c=DNS:localhost,IP:127.0.0.1" -keystore conf/server.keystore
RUN /opt/keycloak/bin/kc.sh build

#FROM gcr.io/distroless/java21-debian13
FROM debian:13-slim

ARG app_env=dev
ENV APP_ENV=$app_env

ENV DEBIAN_FRONTEND=noninteractive

#USER keycloak

#RUN ln -fs /usr/share/zoneinfo/America/Argentina/Buenos_Aires /etc/localtime
#RUN dpkg-reconfigure -f noninteractive tzdata

RUN apt-get update && \
    apt-get install -y --no-install-recommends \
        openjdk-21-jre-headless \
        ca-certificates \
    && rm -rf /var/lib/apt/lists/*

# Volver a instalar tu certificado también en la imagen final
#COPY mycertificate.crt /usr/local/share/ca-certificates/mycertificate.crt
RUN update-ca-certificates

COPY --from=builder /opt/keycloak/ /opt/keycloak/

# Agrego variable para que no cachee desde acá
ARG CACHEBUST

COPY --chmod=550 ./entrypoint.sh /usr/local/bin/entrypoint.sh

WORKDIR /opt/keycloak
