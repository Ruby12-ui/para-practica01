SET QUOTED_IDENTIFIER ON;
GO
-- Crea la base de datos
CREATE DATABASE edufuturo_db;
GO
USE edufuturo_db;
GO

-- Locales físicos
CREATE TABLE sede (
    id BIGINT IDENTITY PRIMARY KEY,
    nombre NVARCHAR(80) NOT NULL UNIQUE,
    ciudad NVARCHAR(60) NOT NULL,
    created_at  DATETIME2     NOT NULL DEFAULT GETDATE(),
    updated_at  DATETIME2     NOT NULL DEFAULT GETDATE(),
    deleted_at  DATETIME2     NULL,
    restored_at DATETIME2     NULL
);
-- Vendedores
CREATE TABLE promotor (
    id BIGINT IDENTITY PRIMARY KEY,
    codigo NVARCHAR(10) NOT NULL UNIQUE,
    nombre NVARCHAR(100) NOT NULL,
    created_at  DATETIME2     NOT NULL DEFAULT GETDATE(),
    updated_at  DATETIME2     NOT NULL DEFAULT GETDATE(),
    deleted_at  DATETIME2     NULL,
    restored_at DATETIME2     NULL
);
-- Docentes
CREATE TABLE profesor (
    id BIGINT IDENTITY PRIMARY KEY,
    nombre NVARCHAR(100) NOT NULL,
    created_at  DATETIME2     NOT NULL DEFAULT GETDATE(),
    updated_at  DATETIME2     NOT NULL DEFAULT GETDATE(),
    deleted_at  DATETIME2     NULL,
    restored_at DATETIME2     NULL
);
-- Carreras que ofrece el instituto
CREATE TABLE carrera (
    id BIGINT IDENTITY PRIMARY KEY,
    nombre NVARCHAR(100) NOT NULL UNIQUE,
    created_at  DATETIME2     NOT NULL DEFAULT GETDATE(),
    updated_at  DATETIME2     NOT NULL DEFAULT GETDATE(),
    deleted_at  DATETIME2     NULL,
    restored_at DATETIME2     NULL
);
-- Cada curso pertenece a una carrera y tiene un profesor
CREATE TABLE curso (
    id BIGINT IDENTITY PRIMARY KEY,
    nombre NVARCHAR(100) NOT NULL,
    carrera_id BIGINT NOT NULL REFERENCES carrera(id),
    profesor_id BIGINT NOT NULL REFERENCES profesor(id),
    created_at  DATETIME2     NOT NULL DEFAULT GETDATE(),
    updated_at  DATETIME2     NOT NULL DEFAULT GETDATE(),
    deleted_at  DATETIME2     NULL,
    restored_at DATETIME2     NULL
);
-- TABLA MAESTRA
-- Restricciones: DNI de 8 números y correo con @
CREATE TABLE estudiante (
    id BIGINT IDENTITY PRIMARY KEY,
    dni NVARCHAR(8) NOT NULL CHECK (LEN(dni) = 8 AND dni NOT LIKE '%[^0-9]%'),
    nombres NVARCHAR(80) NOT NULL,
    apellidos NVARCHAR(80) NOT NULL,
    email NVARCHAR(120) NOT NULL CHECK (email LIKE '%_@_%'),
    telefono NVARCHAR(15) NULL,
    created_at  DATETIME2     NOT NULL DEFAULT GETDATE(),
    updated_at  DATETIME2     NOT NULL DEFAULT GETDATE(),
    deleted_at  DATETIME2     NULL,
    restored_at DATETIME2     NULL
);
-- Matrícula: promotor y sede son obligatorios (NOT NULL)
CREATE TABLE matricula (
    id BIGINT IDENTITY PRIMARY KEY,
    estudiante_id BIGINT NOT NULL REFERENCES estudiante(id),
    carrera_id BIGINT NOT NULL REFERENCES carrera(id),
    promotor_id BIGINT NOT NULL REFERENCES promotor(id),
    sede_id BIGINT NOT NULL REFERENCES sede(id),
    periodo NVARCHAR(7) NOT NULL,
    fecha_matricula DATETIME2 NOT NULL DEFAULT SYSDATETIME(),
    created_at  DATETIME2     NOT NULL DEFAULT GETDATE(),
    updated_at  DATETIME2     NOT NULL DEFAULT GETDATE(),
    deleted_at  DATETIME2     NULL,
    restored_at DATETIME2     NULL
);
GO

-- Únicos solo entre registros activos (los eliminados no estorban)
CREATE UNIQUE INDEX uq_estudiante_dni ON estudiante(dni) WHERE deleted_at IS NULL;
CREATE UNIQUE INDEX uq_estudiante_email ON estudiante(email) WHERE deleted_at IS NULL;
CREATE UNIQUE INDEX uq_matricula ON matricula(estudiante_id, carrera_id, periodo) WHERE deleted_at IS NULL;
GO

-- DATOS DE EJEMPLO (cámbialos por los del catálogo)
INSERT INTO sede (nombre, ciudad) VALUES (N'Sede Centro', N'Lima'), (N'Sede Sur', N'Cañete'), (N'Sede Norte', N'Trujillo');
INSERT INTO promotor (codigo, nombre) VALUES ('PR001', N'Marta Solís'), ('PR002', N'Kevin Ortiz'), ('PR003', N'Elena Campos');
INSERT INTO profesor (nombre) VALUES (N'Carlos Medina'), (N'Patricia Rivas'), (N'Raúl Espinoza');
INSERT INTO carrera (nombre) VALUES (N'Desarrollo de Software'), (N'Administración'), (N'Contabilidad');
INSERT INTO curso (nombre, carrera_id, profesor_id) VALUES
(N'Programación', 1, 1), (N'Base de Datos', 1, 1), (N'Gestión Empresarial', 2, 2), (N'Contabilidad General', 3, 3), (N'Costos', 3, 3);

INSERT INTO estudiante (dni, nombres, apellidos, email, telefono) VALUES
('70000001', N'Ana', N'Torres Ruiz', 'alumno1@correo.com', '900000001'),
('70000002', N'Luis', N'Ramos Díaz', 'alumno2@correo.com', '900000002'),
('70000003', N'María', N'Quispe Flores', 'alumno3@correo.com', '900000003'),
('70000004', N'José', N'Huamán Soto', 'alumno4@correo.com', '900000004'),
('70000005', N'Carla', N'Mendoza Vega', 'alumno5@correo.com', '900000005'),
('70000006', N'Pedro', N'Salas Núñez', 'alumno6@correo.com', '900000006'),
('70000007', N'Lucía', N'Paredes León', 'alumno7@correo.com', '900000007'),
('70000008', N'Diego', N'Castro Rojas', 'alumno8@correo.com', '900000008'),
('70000009', N'Rosa', N'Chávez Luna', 'alumno9@correo.com', '900000009'),
('70000010', N'Jorge', N'Vargas Peña', 'alumno10@correo.com', '900000010');

INSERT INTO matricula (estudiante_id, carrera_id, promotor_id, sede_id, periodo) VALUES
(1, 1, 1, 1, '2026-I'),
(2, 2, 2, 2, '2026-I'),
(3, 3, 3, 3, '2026-I'),
(4, 1, 1, 1, '2026-I'),
(5, 2, 2, 2, '2026-I'),
(6, 3, 3, 3, '2026-I'),
(7, 1, 1, 1, '2026-I'),
(8, 2, 2, 2, '2026-I'),
(9, 3, 3, 3, '2026-I'),
(10, 1, 1, 1, '2026-I');
GO
