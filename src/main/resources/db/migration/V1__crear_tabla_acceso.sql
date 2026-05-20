CREATE TABLE acceso (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    nombre_persona VARCHAR(255) NOT NULL,
    tipo_acceso VARCHAR(50) NOT NULL,
    departamento_id BIGINT NOT NULL,
    fecha_ingreso DATETIME
);