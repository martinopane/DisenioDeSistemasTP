FROM grafana/loki:2.9.0

ARG app_env=dev
ENV APP_ENV=$app_env

ENV DEBIAN_FRONTEND=noninteractive

USER root

#RUN ln -fs /usr/share/zoneinfo/America/Argentina/Buenos_Aires /etc/localtime
#RUN dpkg-reconfigure -f noninteractive tzdata

# Agrego variable para que no cachee desde acá
ARG CACHEBUST

COPY --chmod=755 ./entrypoint.sh /usr/local/bin/entrypoint.sh

#WORKDIR /opt/keycloak
