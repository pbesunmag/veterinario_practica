Drop database if exists mis_trucos_de_magia;

CREATE DATABASE mis_trucos_de_magia;
use mis_trucos_de_magia;

create table repertorio (
id INT,
nombre varchar (50),
tipo varchar (30),
duracion INT
);

insert INTO repertorio (id, nombre, tipo, duracion) VALUES (1, 'Dado pasa pasa', 'Cómica', 3);
insert INTO repertorio (id, nombre, tipo, duracion) VALUES (2, 'WOW', 'Cartomagia', 3);
insert INTO repertorio (id, nombre, tipo, duracion) VALUES (3, 'Assistants Revenge', 'Gran Ilusión', 2);

Select * from repertorio;