-- Crea la base de datos 'agregador' si no existe.
CREATE DATABASE IF NOT EXISTS `agregador`;

-- Crea el usuario para la aplicación si no existe.
CREATE USER IF NOT EXISTS 'agregador'@'%' IDENTIFIED BY 'agregador';

-- Otorga todos los privilegios en la base de datos 'agregador' al usuario.
GRANT ALL PRIVILEGES ON agregador.* TO 'agregador'@'%';

-- (Aquí puedes mantener la creación de las otras bases de datos si las necesitas)
CREATE DATABASE IF NOT EXISTS `estadisticas`;
CREATE USER IF NOT EXISTS 'estadisticas'@'%' IDENTIFIED BY 'estadisticas';
GRANT ALL PRIVILEGES ON estadisticas.* TO 'estadisticas'@'%';

-- Aplica los cambios de privilegios.
FLUSH PRIVILEGES;