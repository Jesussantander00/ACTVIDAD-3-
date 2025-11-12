CREATE DATABASE IF NOT EXISTS bd_pruebas;
USE bd_pruebas;

CREATE TABLE IF NOT EXISTS Pelicula (
  Id INT AUTO_INCREMENT PRIMARY KEY,
  Titulo VARCHAR(200) NOT NULL
);

USE bd_pruebas;
SET autocommit = 0;
START TRANSACTION;

INSERT INTO Pelicula (Titulo) VALUES ('Matrix X');

SELECT SLEEP(20);  -- deja la transacción pausada unos segundos

COMMIT;

SET autocommit = 0;
START TRANSACTION;

INSERT INTO Pelicula (Titulo) VALUES ('Avatar Y');

SELECT SLEEP(20);  -- deja la transacción pausada

-- Luego elige:
-- COMMIT;    -- para confirmar
-- o
-- ROLLBACK;  -- para revertir



