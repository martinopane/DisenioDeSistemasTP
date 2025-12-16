USE `estadisticas`;


CREATE TABLE IF NOT EXISTS hibernate_sequence (
                                                  next_val BIGINT
) ENGINE=InnoDB;

INSERT INTO hibernate_sequence (next_val) SELECT 1 WHERE NOT EXISTS (SELECT * FROM hibernate_sequence);


CREATE TABLE IF NOT EXISTS provincia (
                                         id BIGINT NOT NULL AUTO_INCREMENT,
                                         nombre VARCHAR(255) UNIQUE,
                                         PRIMARY KEY (id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS categoria (
                                         id BIGINT NOT NULL, -- Usará hibernate_sequence
                                         nombre VARCHAR(255) UNIQUE,
                                         cantidadHechosTotales INT,
                                         PRIMARY KEY (id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS coleccion (
                                         id BIGINT NOT NULL, -- Usará hibernate_sequence
                                         handle VARCHAR(255) UNIQUE,
                                         nombre VARCHAR(255),
                                         PRIMARY KEY (id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS generacionEstadisticas (
                                                      id BIGINT NOT NULL AUTO_INCREMENT,
                                                      fechaGeneracion DATE,
                                                      PRIMARY KEY (id)
) ENGINE=InnoDB;



CREATE TABLE IF NOT EXISTS estadisticaSolicitudes (
                                                      id BIGINT NOT NULL,
                                                      generacion_estadisticas_id BIGINT,
                                                      solicitudesTotales INT,
                                                      solicitudesSpam INT,
                                                      PRIMARY KEY (id),
                                                      FOREIGN KEY (generacion_estadisticas_id) REFERENCES generacionEstadisticas(id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS estadisticaHoraCategoria (
                                                        id BIGINT NOT NULL,
                                                        generacion_estadisticas_id BIGINT,
                                                        hora INT,
                                                        cantidad INT,
                                                        categoria_id BIGINT,
                                                        PRIMARY KEY (id),
                                                        FOREIGN KEY (generacion_estadisticas_id) REFERENCES generacionEstadisticas(id),
                                                        FOREIGN KEY (categoria_id) REFERENCES categoria(id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS estadisticaProvinciaCategoria (
                                                             id BIGINT NOT NULL,
                                                             generacion_estadisticas_id BIGINT,
                                                             cantidad INT,
                                                             provincia_id BIGINT,
                                                             categoria_id BIGINT,
                                                             PRIMARY KEY (id),
                                                             FOREIGN KEY (generacion_estadisticas_id) REFERENCES generacionEstadisticas(id),
                                                             FOREIGN KEY (provincia_id) REFERENCES provincia(id),
                                                             FOREIGN KEY (categoria_id) REFERENCES categoria(id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS estadisticaProvinciaColeccion (
                                                             id BIGINT NOT NULL,
                                                             generacion_estadisticas_id BIGINT,
                                                             cantidad INT,
                                                             provincia_id BIGINT,
                                                             coleccion_id BIGINT,
                                                             PRIMARY KEY (id),
                                                             FOREIGN KEY (generacion_estadisticas_id) REFERENCES generacionEstadisticas(id),
                                                             FOREIGN KEY (provincia_id) REFERENCES provincia(id),
                                                             FOREIGN KEY (coleccion_id) REFERENCES coleccion(id)
) ENGINE=InnoDB;
