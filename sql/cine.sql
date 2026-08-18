-- ============================================================
-- Base de datos Cine - Guia GFPI-F-135 (Java EE / MVC)
-- Paso 3.4 de la guia: crear BD Cine con tablas Pelicula y Genero
-- Ejecutar en phpMyAdmin (XAMPP: Apache + MySQL activos)
-- ============================================================

CREATE DATABASE IF NOT EXISTS Cine
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE Cine;

CREATE TABLE Genero (
    idGenero INT PRIMARY KEY AUTO_INCREMENT,
    nombreGenero VARCHAR(50) NOT NULL
);

CREATE TABLE Pelicula (
    idPelicula INT PRIMARY KEY AUTO_INCREMENT,
    tituloPelicula VARCHAR(60) NOT NULL,
    fechaEstreno DATE,
    generoPelicula INT,
    precioPelicula DECIMAL(6,2),
    CONSTRAINT fk_genero_pelicula FOREIGN KEY (generoPelicula)
        REFERENCES Genero(idGenero)
);

-- 5 generos de ejemplo (paso 3.4)
INSERT INTO Genero (nombreGenero) VALUES
    ('Accion'),
    ('Comedia'),
    ('Infantil'),
    ('Terror'),
    ('Drama');

-- 3 peliculas de ejemplo (paso 3.4)
INSERT INTO Pelicula (tituloPelicula, fechaEstreno, generoPelicula, precioPelicula) VALUES
    ('Duro de Matar', '1988-07-15', 1, 8500.00),
    ('Toy Story', '1995-11-22', 3, 7000.00),
    ('El Conjuro', '2013-07-19', 4, 9000.00);

-- Tercera tabla: Sala (salas de cine)
CREATE TABLE Sala (
    idSala INT PRIMARY KEY AUTO_INCREMENT,
    nombreSala VARCHAR(50) NOT NULL,
    capacidadSala INT NOT NULL
);

INSERT INTO Sala (nombreSala, capacidadSala) VALUES
    ('Sala 1', 80),
    ('Sala 2', 120),
    ('Sala VIP', 40);

-- ------------------------------------------------------------
-- Paso siguiente (manual, en phpMyAdmin -> Privilegios):
-- Crear usuario "usuario" con host "Local", password "usuario1234",
-- y otorgarle todos los privilegios sobre la base de datos Cine.
-- GlassFish exige que la BD tenga contrasena para poder conectarse.
-- ------------------------------------------------------------
