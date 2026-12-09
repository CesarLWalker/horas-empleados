CREATE TABLE puestos (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL UNIQUE,
    descripcion VARCHAR(500),
    sueldo_base_diario DECIMAL(12,2),
    activo BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

CREATE TABLE empleados (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    apellidos VARCHAR(150) NOT NULL,
    documento VARCHAR(20) NOT NULL UNIQUE,
    email VARCHAR(150) UNIQUE,
    telefono VARCHAR(30),
    puesto_id BIGINT NOT NULL,
    sueldo_diario DECIMAL(12,2) NOT NULL,
    fecha_ingreso DATE NOT NULL,
    activo BOOLEAN NOT NULL DEFAULT TRUE,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_empleado_puesto FOREIGN KEY (puesto_id) REFERENCES puestos(id),
    INDEX idx_empleado_puesto (puesto_id),
    INDEX idx_empleado_activo (activo)
);

CREATE TABLE registros_horas (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    empleado_id BIGINT NOT NULL,
    fecha DATE NOT NULL,
    horas_normales DECIMAL(5,2) NOT NULL DEFAULT 0,
    horas_extra DECIMAL(5,2) NOT NULL DEFAULT 0,
    observaciones VARCHAR(500),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_registro_empleado FOREIGN KEY (empleado_id) REFERENCES empleados(id) ON DELETE CASCADE,
    CONSTRAINT uq_registro_empleado_fecha UNIQUE (empleado_id, fecha),
    CONSTRAINT chk_horas_normales CHECK (horas_normales >= 0 AND horas_normales <= 24),
    CONSTRAINT chk_horas_extra CHECK (horas_extra >= 0 AND horas_extra <= 12),
    INDEX idx_registro_fecha (fecha),
    INDEX idx_registro_empleado_fecha (empleado_id, fecha)
);