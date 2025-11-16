# Etapa 1: Construcción de la aplicación
FROM node:20-alpine AS builder
# alpine

# dependencias del sistema necesarias
#echo "https://dl-cdn.alpinelinux.org/alpine/v3.21/main" > /etc/apk/repositories && \
    #echo "https://dl-cdn.alpinelinux.org/alpine/v3.21/community" >> /etc/apk/repositories && \
    #apk update && \
RUN apk add --no-cache \
    libc6-compat

# Establece el directorio de trabajo dentro del contenedor
WORKDIR /app

# Copia package.json y package-lock.json (si existe)
#COPY ./package*.json ./

# --- Habilitar pnpm via Corepack ---
RUN corepack enable && corepack prepare pnpm@latest --activate

# Copia package.json y pnpm-lock.yaml si existe
# (pnpm necesita el lockfile para reproducibilidad)
COPY package*.json pnpm-lock.yaml* ./

#RUN npm ci --no-audit

ARG VITE_BASE_URL="/" 
ENV VITE_BASE_URL=${VITE_BASE_URL}

# Usa cache de BuildKit para /root/.npm; si hay lockfile usa npm ci, si no usa npm install
#RUN --mount=type=cache,target=/root/.npm \
    #if [ -f package-lock.json ]; then \
      #npm ci --prefer-offline --no-audit --no-fund --loglevel=error; \
    #else \
      #npm install --no-audit --no-fund --loglevel=verbose; \
    #fi

# Instalar dependencias usando pnpm + cache de BuildKit
RUN --mount=type=cache,target=/root/.local/share/pnpm/store \
    pnpm install --no-frozen-lockfile
    #pnpm install --frozen-lockfile

# Instala las dependencias de la aplicación
#RUN npm install --loglevel verbose
#--frozen-lockfile

# Copia el resto de los archivos de la aplicación
COPY ./index.html ./
COPY ./vite.config.js ./
COPY ./src ./src
COPY ./config.js.template ./

# Construye la aplicación para producción
#RUN npm run build

# Construir el proyecto
RUN pnpm run build

# Etapa 2: Servir la aplicación con un servidor web liviano
FROM nginx:stable-alpine

# pequeño ajuste: eliminar configs innecesarias
RUN rm -rf /usr/share/nginx/html/*

RUN apk add --no-cache \
    ca-certificates \
    curl \
    openssl

# Copia los archivos de construcción desde la etapa anterior
COPY --from=builder /app/dist /usr/share/nginx/html

# Copia un archivo de configuración personalizado para Nginx (opcional)
COPY ./nginx.conf /etc/nginx/conf.d/default.conf

# copiar script de entrypoint para inyectar variables runtime
COPY --chmod=550 ./entrypoint.sh /usr/local/bin/entrypoint.sh

# copia plantillas para config runtime
#COPY ./config.js.template /usr/share/nginx/html/config.js.template
