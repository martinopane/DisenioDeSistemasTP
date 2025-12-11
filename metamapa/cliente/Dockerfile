# Etapa 1: Construcción de la aplicación
FROM node:20-alpine AS builder

RUN apk add --no-cache libc6-compat
WORKDIR /app

# Habilitar pnpm via Corepack
RUN corepack enable && corepack prepare pnpm@latest --activate

# Copia dependencias
COPY package*.json pnpm-lock.yaml* ./

ARG VITE_BASE_URL="/"
ENV VITE_BASE_URL=${VITE_BASE_URL}

# Instalar dependencias
RUN --mount=type=cache,target=/root/.local/share/pnpm/store \
    pnpm install --no-frozen-lockfile

# Copia el código fuente
COPY ./index.html ./
COPY ./vite.config.js ./
COPY ./src ./src
COPY ./public ./public
COPY ./tailwind.config.cjs ./
COPY ./postcss.config.cjs ./
# Construir el proyecto
RUN pnpm run build

# Etapa 2: Servir la aplicación con Nginx
FROM nginx:stable-alpine

# Limpiar la carpeta por defecto de Nginx
RUN rm -rf /usr/share/nginx/html/*

RUN apk add --no-cache \
    ca-certificates \
    curl \
    openssl

# --- CORRECCIÓN 1: La ruta de destino debe coincidir con el root de nginx.conf ---
# Antes tenías /home/usr/share/... (sobraba /home)
COPY --from=builder /app/dist/ /usr/share/nginx/html/

# Copia la configuración de Nginx
COPY ./nginx.conf /etc/nginx/conf.d/default.conf

# Copia el script de entrypoint
COPY --chmod=550 ./entrypoint.sh /usr/local/bin/entrypoint.sh

# Copia la plantilla de configuración (mantenemos la ruta original por si el script la busca ahí)
COPY ./config.js.template /home/config.js.template

# --- CORRECCIÓN 2: Ejecutar el entrypoint para procesar variables y luego iniciar Nginx ---
ENTRYPOINT ["/usr/local/bin/entrypoint.sh"]
CMD ["nginx", "-g", "daemon off;"]