SET SQL_SAFE_UPDATES =0;
DROP DATABASE IF EXISTS compania_teatro;
CREATE database compania_teatro;
use compania_teatro;

CREATE TABLE actores (
id int primary key auto_increment,
nombre varchar (100),
edad INT
);

INSERT INTO actores (nombre, edad) VALUES ('Carlos', 28);
INSERT INTO actores (nombre, edaD) values ('Elena', 24);

UPDATE actores SET edad = 29 WHERE nombre = 'CARLOS';
SELECT * FROM actores WHERE edad > 25;
