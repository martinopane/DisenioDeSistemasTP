#!/bin/sh
# filepath: ./grafana/grafana-entrypoint.sh

# Ajustar permisos antes de iniciar Grafana
sudo chown -R 472:472 /var/lib/grafana
sudo chmod -R 755 /var/lib/grafana

# Ejecutar el entrypoint original de la imagen
exec /run.sh "$@"
