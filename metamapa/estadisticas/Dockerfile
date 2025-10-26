ARG MAVEN_TAG=3.9.11-eclipse-temurin-21-noble
ARG ECLIPSE_TEMURIN_TAG=21-jdk

# Etapa 1
FROM maven:${MAVEN_TAG} AS builder

WORKDIR /app/

COPY ./metamapa/estadisticas/pom.xml /app/pom.xml
RUN /usr/local/bin/mvn-entrypoint.sh mvn dependency:go-offline

# Módulos
COPY ./metamapa/estadisticas/src/ /app/src/

COPY ./metamapa/estadisticas/entrypoint.jdk.sh /usr/local/bin/entrypoint.sh
RUN chmod 550 /usr/local/bin/entrypoint.sh
RUN ["/usr/local/bin/entrypoint.sh"]

RUN /usr/local/bin/mvn-entrypoint.sh mvn package

################################################################################

# Etapa 2
FROM eclipse-temurin:${ECLIPSE_TEMURIN_TAG} AS java

ARG app_env=dev
ENV APP_ENV=$app_env

# Evita que debconf intente usar interfaces interactivas.
ENV DEBIAN_FRONTEND=noninteractive

USER root

RUN apt-get update --fix-missing

# Otras dependencias
RUN apt-get install -y \
  ca-certificates \
  cron
  #base-files \
  #bash \
  #openssl \
  #openssh-client \
  #lsb-release \
  #apt-transport-https \
  #wget \
  #syslog-ng \
  #curl \
  #iputils-ping \
  #zip \
  #unzip \
  #nano \
  #vim \
  #libodbc1 \
  #unixodbc-dev \
  #tdsodbc \
  #odbcinst \
  #freetds-dev

RUN ln -fs /usr/share/zoneinfo/America/Argentina/Buenos_Aires /etc/localtime
RUN dpkg-reconfigure -f noninteractive tzdata

RUN apt-get update --fix-missing

# Limpia los archivos de apt para reducir el tamaño de la imagen.
RUN rm -rf /var/lib/apt/lists/*

COPY --from=builder /app/target/ /home/app/target/
#COPY ./public /app/target/public/

RUN mkdir -p /app/target/
WORKDIR /app/target/

# Agrego variable para que no cachee desde acá
ARG CACHEBUST

# Copia el archivo crontab según el entorno
COPY ./metamapa/estadisticas/crontab/crontab-${app_env} /etc/cron.d/crontab-${app_env}
RUN chmod 644 /etc/cron.d/crontab-${app_env}

# Copia los scripts
COPY ./metamapa/estadisticas/scripts/ /home/scripts/
RUN chmod 550 /home/scripts/*.sh

COPY ./metamapa/estadisticas/entrypoint.jre.sh /usr/local/bin/entrypoint.sh
RUN chmod 550 /usr/local/bin/entrypoint.sh

ENTRYPOINT ["/usr/local/bin/entrypoint.sh"]
