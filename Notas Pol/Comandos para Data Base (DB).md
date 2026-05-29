

| CREATE TABLE             | Crea una tabla o base de datos nueva                | CREATE TABLE (NOMBRE DE LA TABLA) (<br>id INT PRIMARY KEY <br><br>):                                      |
| ------------------------ | --------------------------------------------------- | --------------------------------------------------------------------------------------------------------- |
| Use                      | Usa la base de datos deseada                        | USE (nombre de la base de datos)                                                                          |
| INSERT INTO              | Añade filas o nuevos datos                          | INSERT INTO (nombre de la db) (parámetros de la tabla)<br>VALUES (escribir los valores de los parametros) |
| SELECT                   | Muestra información almacenada                      | SELECT * FROM (db)                                                                                        |
| UPDATE                   | Modifica datos existentes                           | UPDATE (db) SET "parametro de la tabla" = valor;                                                          |
| DELETE                   | Elimina datos, pero mantiene el formato de la tabla | DELETE FROM (db);                                                                                         |
| DROP DATA BASE IF EXISTS | Borra una base de datos si ya existe                |                                                                                                           |

| COMANDOS PARA CREATE | TIPO                             | EJ.          |
| -------------------- | -------------------------------- | ------------ |
| INT                  | Numeros enteros                  | 3            |
| VARCHAR (numero)     | Texto variable con tamaño máximo | VARCHAR(100) |
| PRIMARI KEY          | El DNI de cada fila              |              |
| AUTO_INCREMENT       | Suma sin necesidad de escribirlo |              |
