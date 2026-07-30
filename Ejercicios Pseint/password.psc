Algoritmo password
    Definir contrasenaReal, contrasena Como caracter
	Definir intento como entero
	Definir acertada como logico
	
    contrasenaReal <- "eureka"
    intento <- 3
	acertada <- Falso
	
	Mientras intento > 0 Hacer
		Escribir "Introduce la contraseña:"
		Leer contrasena
		
		
		Si contrasena = contrasenaReal Entonces
			acertada <- Verdadero
			Escribir "Contraseña correcta."
			intento <- 0
			Si intento <> 0 Entonces
			Escribir
			FinSi
		SiNo
			intento <- intento - 1
			Escribir "Contraseña incorrecta. Le quedan " intento " intentos."
		FinSi
		
	FinMientras
	
	Si acertada == Falso Entonces
		Escribir "No te quedan intentos. Acceso denegado."
		
	FinSi
FinAlgoritmo
