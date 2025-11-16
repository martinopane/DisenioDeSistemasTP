# Etapa 1: Construcción de la aplicación
FROM node:20-alpine AS builder

RUN apk add --no-cache \
    libc6-compat

WORKDIR /app

# --- Habilitar pnpm via Corepack ---
RUN corepack enable && corepack prepare pnpm@latest --activate

# Copia package.json y pnpm-lock.yaml si existen
COPY package*.json pnpm-lock.yaml* ./

ARG VITE_BASE_URL="/" 
ENV VITE_BASE_URL=${VITE_BASE_URL}

# Instalar dependencias usando pnpm + cache de BuildKit
RUN --mount=type=cache,target=/root/.local/share/pnpm/store \
    pnpm install --no-frozen-lockfile
    #pnpm install --frozen-lockfile

# Copia el resto de los archivos de la aplicación
COPY ./index.html ./
COPY ./vite.config.js ./
COPY ./src ./src
#COPY ./config.js ./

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
COPY --from=builder /app/dist/ /home/usr/share/nginx/html/

# Copia un archivo de configuración personalizado para Nginx (opcional)
COPY ./nginx.conf /etc/nginx/conf.d/default.conf

# copiar script de entrypoint para inyectar variables runtime
COPY --chmod=550 ./entrypoint.sh /usr/local/bin/entrypoint.sh

# copia plantillas para config runtime
COPY ./config.js.template /home/config.js.template
