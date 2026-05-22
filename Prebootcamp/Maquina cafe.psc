Proceso MaquinaCafe
	Definir opcion Como Entero;
	Definir precio Como Real;
	Definir nombreProducto, confirmacion Como Caracter;
	
	Escribir "---BIENVENIDO AL CAFE DE SEINT---";
	Escribir Sin Saltar "Que desea tomar?";
	
	Escribir "1. Cafe Solo";
	Escribir "2. Cafe con Leche";
	Escribir "3. Cafe Descafeinado";
	Escribir "4. Nada";
	Leer opcion;
	
	Borrar Pantalla;
	
	Segun opcion Hacer
				1:
					nombreProducto <- "Café Solo";
					precio <- 2.00;
				2:
					nombreProducto <- "Café con Leche";
					precio <- 2.50;
				3:
					nombreProducto <- "Café Descafeinado";
					precio <- 2.20;
				De Otro Modo:
					precio <- 0;
			FinSegun
			Si precio > 0 Entonces
				Escribir "Ha seleccionado", nombreProducto;
				Escribir "Son", precio, "euros.";
				Escribir "¿Confirma el pedido? (Si/No)";
				Leer confirmacion;
				
				Si Mayusculas(confirmacion) = "SI" Entonces
					Escribir "Preparando su", nombreProducto;
				SiNo
					Escribir "Pedido cancelado";
				FinSi
			SiNo
				Escribir "Error. Opción no permitida.";
			FinSi
		
			Escribir "---VUELVA OTRO DÍA---";
FinProceso
