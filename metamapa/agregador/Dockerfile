ARG MAVEN_TAG=3.9.11-eclipse-temurin-21-noble
ARG ECLIPSE_TEMURIN_TAG=21-jdk

# Etapa 1
FROM maven:${MAVEN_TAG} AS builder

WORKDIR /app/

COPY ./metamapa/agregador/pom.xml /app/pom.xml
RUN /usr/local/bin/mvn-entrypoint.sh mvn dependency:go-offline

# Módulos
COPY ./metamapa/agregador/src/ /app/src/
RUN /usr/local/bin/mvn-entrypoint.sh mvn verify clean --fail-never


#COPY ./metamapa/agregador/entrypoint.jdk.sh /usr/local/bin/entrypoint.sh
#RUN chmod 550 /usr/local/bin/entrypoint.sh
#RUN ["/usr/local/bin/entrypoint.sh"]

ARG db_host
ENV DB_HOST=$db_host

ARG db_user
ENV DB_USER=$db_user

ARG db_pass
ENV DB_PASS=$db_pass

#RUN sed -i "s,name=\"hibernate\.connection\.url\" value=\".*\",name=\"hibernate\.connection\.url\" value=\"${db_host}\",g" "src/main/resources/META-INF/persistence.xml" \
    #&& sed -i "s,name=\"hibernate\.connection\.username\" value=\".*\",name=\"hibernate\.connection\.username\" value=\"${db_user}\",g" "src/main/resources/META-INF/persistence.xml" \
    #&& sed -i "s,name=\"hibernate\.connection\.password\" value=\".*\",name=\"hibernate\.connection\.password\" value=\"${db_pass}\",g" "src/main/resources/META-INF/persistence.xml"

RUN /usr/local/bin/mvn-entrypoint.sh mvn package

################################################################################

# Etapa 2
FROM eclipse-temurin:${ECLIPSE_TEMURIN_TAG} AS java

ARG env
ENV APP_ENV=$env

ARG debug=0
ENV APP_DEBUG=$debug

# Evita que debconf intente usar interfaces interactivas.
ENV DEBIAN_FRONTEND=noninteractive

USER root

RUN apt-get update --fix-missing

# Otras dependencias
RUN apt-get install -y \
  ca-certificates
  #cron \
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

COPY --from=builder /app/target/ /app/target/
#COPY ./public /app/target/public/
WORKDIR /app/target/

# Agrego variable para que no cachee desde acá
ARG CACHEBUST

COPY ./metamapa/agregador/entrypoint.jre.sh /usr/local/bin/entrypoint.sh
RUN chmod 550 /usr/local/bin/entrypoint.sh

EXPOSE 8080 8081

ENTRYPOINT ["/usr/local/bin/entrypoint.sh"]
