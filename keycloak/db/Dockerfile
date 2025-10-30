FROM postgres:15

# Instala los locales necesarios
RUN apt-get update && apt-get install -y locales \
    && sed -i '/es_AR.UTF-8/s/^# //g' /etc/locale.gen \
    && locale-gen

# Establece el locale por defecto
ENV LANG es_AR.UTF-8
ENV LANGUAGE es_AR:es
ENV LC_ALL es_AR.UTF-8
