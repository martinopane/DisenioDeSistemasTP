FROM registry.access.redhat.com/ubi9 AS ubi-micro-build

RUN mkdir -p /mnt/rootfs
RUN dnf install --installroot /mnt/rootfs \
    bash \
    --releasever 9 --setopt install_weak_deps=false --nodocs -y && \
    dnf --installroot /mnt/rootfs clean all && \
    rpm --root /mnt/rootfs -e --nodeps setup

#COPY mycertificate.crt /etc/pki/ca-trust/source/anchors/mycertificate.crt
RUN update-ca-trust

FROM quay.io/keycloak/keycloak:latest AS builder

COPY --from=ubi-micro-build /mnt/rootfs /

COPY --from=ubi-micro-build /etc/pki /etc/pki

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

FROM quay.io/keycloak/keycloak:latest

ARG app_env=dev
ENV APP_ENV=$app_env

#USER root

#RUN ln -fs /usr/share/zoneinfo/America/Argentina/Buenos_Aires /etc/localtime
#RUN dpkg-reconfigure -f noninteractive tzdata

COPY --from=builder /opt/keycloak/ /opt/keycloak/

# Agrego variable para que no cachee desde acá
ARG CACHEBUST

COPY --chmod=550 ./keycloak/entrypoint.sh /usr/local/bin/entrypoint.sh
