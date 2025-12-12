#!/bin/sh
# filepath: ./grafana/grafana-entrypoint.sh

# Ajustar permisos antes de iniciar Grafana
chown -R grafana:root /var/lib/grafana
chmod -R 755 /var/lib/grafana

# Ejecutar el entrypoint original de la imagen
exec su -s /bin/sh grafana -c "/run.sh '$@'"
