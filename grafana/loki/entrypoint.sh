#!/bin/sh
# filepath: ./grafana/loki/entrypoint.sh

# Ajustar permisos antes de iniciar Loki
chown -R loki:loki /tmp/loki
chown -R loki:loki /var/loki
chown -R loki:loki /wal

chmod -R 755 /tmp/loki
chmod -R 755 /var/loki
chmod -R 755 /wal

# Ejecutar el proceso principal de Loki
exec su -s /bin/sh loki -c "/usr/bin/loki '$@'"