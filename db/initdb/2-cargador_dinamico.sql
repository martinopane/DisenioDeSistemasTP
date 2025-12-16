USE `cargador_dinamico_1`;

CREATE TABLE IF NOT EXISTS ubicacion (
                                         id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                         latitud DOUBLE,
                                         longitud DOUBLE
) ENGINE=InnoDB;


CREATE TABLE IF NOT EXISTS categorias (
                                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                          nombre VARCHAR(255)
) ENGINE=InnoDB;


CREATE TABLE IF NOT EXISTS fuente (
                                      id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                      tipo_fuente VARCHAR(50)
) ENGINE=InnoDB;


CREATE TABLE IF NOT EXISTS contribuyente (
                                             id_contribuyente BIGINT AUTO_INCREMENT PRIMARY KEY,
                                             nombre VARCHAR(255) NOT NULL,
                                             apellido VARCHAR(255) NOT NULL,
                                             fecha_nacimiento DATE NOT NULL
) ENGINE=InnoDB;


CREATE TABLE IF NOT EXISTS etiquetas (
                                         id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                         nombreEtiqueta VARCHAR(255)
) ENGINE=InnoDB;


CREATE TABLE IF NOT EXISTS estado_solicitud (
                                                id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                                estado_solicitud VARCHAR(31) NOT NULL
) ENGINE=InnoDB;


CREATE TABLE IF NOT EXISTS hechos (
                                      id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                      titulo VARCHAR(255),
                                      descripcion TEXT,
                                      fecha_hecho DATE,
                                      fecha_carga DATE,
                                      origen VARCHAR(50),
                                      visible BIT(1),
                                      anonimo BIT(1),
                                      estado VARCHAR(50),
                                      categoria_id BIGINT,
                                      ubicacion_id BIGINT,
                                      fuente_id BIGINT,
                                      contribuyente_id BIGINT,
                                      FOREIGN KEY (categoria_id) REFERENCES categorias(id),
                                      FOREIGN KEY (ubicacion_id) REFERENCES ubicacion(id),
                                      FOREIGN KEY (fuente_id) REFERENCES fuente(id),
                                      FOREIGN KEY (contribuyente_id) REFERENCES contribuyente(id_contribuyente)
) ENGINE=InnoDB;


CREATE TABLE IF NOT EXISTS contenido_multimedia (
                                                    id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                                    nombre_archivo VARCHAR(255),
                                                    tipo_mime VARCHAR(255),
                                                    fechaSubida DATETIME(6),
                                                    datos LONGBLOB,
                                                    hecho_id BIGINT NOT NULL,
                                                    FOREIGN KEY (hecho_id) REFERENCES hechos(id)
) ENGINE=InnoDB;

-- Tabla intermedia Hecho-Etiqueta
CREATE TABLE IF NOT EXISTS hecho_etiqueta (
                                              hecho_id BIGINT NOT NULL,
                                              etiqueta_id BIGINT NOT NULL,
                                              PRIMARY KEY (hecho_id, etiqueta_id),
                                              FOREIGN KEY (hecho_id) REFERENCES hechos(id),
                                              FOREIGN KEY (etiqueta_id) REFERENCES etiquetas(id)
) ENGINE=InnoDB;

-- Tabla para Cuenta
CREATE TABLE IF NOT EXISTS cuentas (
                                       id_usuario BIGINT AUTO_INCREMENT PRIMARY KEY,
                                       nombre_usuario VARCHAR(255) NOT NULL UNIQUE,
                                       pass VARCHAR(255),
                                       defaultAnonimo BIT(1),
                                       esAdmin BIT(1),
                                       id_contribuyente BIGINT NOT NULL UNIQUE,
                                       FOREIGN KEY (id_contribuyente) REFERENCES contribuyente(id_contribuyente)
) ENGINE=InnoDB;


CREATE TABLE IF NOT EXISTS solicitudes_eliminacion (
                                                       id INT AUTO_INCREMENT PRIMARY KEY,
                                                       descripcion TEXT,
                                                       fecha_solicitud DATE NOT NULL,
                                                       fecha_resolucion DATE,
                                                       id_solicitante BIGINT,
                                                       resuelto_por_id BIGINT,
                                                       estado_id BIGINT,
                                                       hecho_id BIGINT NOT NULL,
                                                       FOREIGN KEY (id_solicitante) REFERENCES cuentas(id_usuario),
                                                       FOREIGN KEY (resuelto_por_id) REFERENCES cuentas(id_usuario),
                                                       FOREIGN KEY (estado_id) REFERENCES estado_solicitud(id),
                                                       FOREIGN KEY (hecho_id) REFERENCES hechos(id)
) ENGINE=InnoDB;
