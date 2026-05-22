Algoritmo CalculadoraDescuento
	Definir precio, descuento, preciofinal Como real
	
	Escribir "Indica el total de su precio, por favor."
	Leer precio
	
	Escribir "Muy bién. ¿Y de cuanto quiere el descuento? (10/20/30)"
	Leer descuento
	
	preciofinal <- precio - (precio * descuento / 100)
	
	Escribir "Con ese descuento su total a pagar es " preciofinal, " ."

FinAlgoritmo
	