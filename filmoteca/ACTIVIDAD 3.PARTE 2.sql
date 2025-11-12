CREATE DATABASE IF NOT EXISTS filmoteca;
USE filmoteca;

DROP TABLE IF EXISTS pelicula;
CREATE TABLE pelicula (
  id INT PRIMARY KEY,
  titulo VARCHAR(200) NOT NULL,
  version INT NOT NULL DEFAULT 0
);

INSERT INTO pelicula (id, titulo, version) VALUES (10, 'Gladiador', 0)
ON DUPLICATE KEY UPDATE titulo='Gladiador', version=0;
