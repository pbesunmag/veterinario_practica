Algoritmo MagoDeLosPlanos
	// 1. Definición de todas las variables (Corregido: elementos_elegidos es Caracter)
	Definir nombre, respuesta_lealtad, comandante, decision, elementos_elegidos Como Caracter;
	Definir magia, contador_elementos Como Entero;
	
	Escribir "Saludos, Mago de los Planos. ¿Cuál es vuestro nombre?";
	Leer nombre;
	
	Escribir "Encantado, ", nombre, ". ¿Sois amigo o enemigo? (Amigo/Enemigo)";
	Leer respuesta_lealtad;
	
	Si Mayusculas(respuesta_lealtad) = "AMIGO" Entonces
		Escribir "Es un alivio contar con tan poderoso aliado.";
	SiNo
		Escribir "¿Osas enfrentarte a mí? ¡Sumérgete en las tinieblas! A no ser que te rindas... ¿Te rindes? (Si/No)";
		Leer decision;
		
		Si Mayusculas(decision) = "SI" Entonces
			Escribir "Está bien... Pero te lo advierto. Un paso en falso y serás pasto de carroñeros.";
		SiNo
			Escribir "Tú te lo has buscado... ¡BOLA DE FUEGO!";
		FinSi 
	FinSi 
	
	Escribir "Supongo que has venido en busca de un comandante (Si/No)";
	Leer decision;
	
	Si Mayusculas(decision) = "SI" Entonces
		Escribir "Entonces has acudido al hombre indicado.";
	SiNo
		Escribir "No trates de jugar conmigo. Todos venís a por lo mismo.";
	FinSi
	
	Escribir "Poderosa es la magia que nos rodea. Pura y temible. Vida y muerte.";
	Escribir Sin Saltar "Pronuncia el nombre de tu comandante: "; 
	Leer comandante;
	
	// INICIALIZACIÓN (Crucial para que no de error)
	elementos_elegidos <- ""; 
	contador_elementos <- 0; 
	decision <- "Si"; 
	
	Mientras Mayusculas(decision) = "SI" Hacer
		Escribir "¿Y qué requiere para su invocación? (1:Fuego, 2:Agua, 3:Bosque, 4:Luz, 5:Oscuridad 6:Maná)";
		Leer magia;
		
		Segun magia Hacer
			1: 
				Escribir "Ah, el Fuego... Volátil y peligroso.";
				elementos_elegidos <- Concatenar(elementos_elegidos, "Fuego ");
				contador_elementos <- contador_elementos + 1;
			2: 
				Escribir "No subestimes el poder del Agua.";
				elementos_elegidos <- Concatenar(elementos_elegidos, "Agua ");
				contador_elementos <- contador_elementos + 1;
			3: 
				Escribir "El credo del Bosque es claro.";
				elementos_elegidos <- Concatenar(elementos_elegidos, "Bosque ");
				contador_elementos <- contador_elementos + 1;
			4: 
				Escribir "La Luz te ilumina.";
				elementos_elegidos <- Concatenar(elementos_elegidos, "Luz ");
				contador_elementos <- contador_elementos + 1;
			5: 
				Escribir "La Oscuridad es poderosa.";
				elementos_elegidos <- Concatenar(elementos_elegidos, "Oscuridad ");
				contador_elementos <- contador_elementos + 1;
			6:
				Escribir "La esencia pura de la magia";
				elementos_elegidos <- Concatenar(elementos_elegidos, "Maná ");
				contador_elementos <- contador_elementos + 1;
			De Otro Modo:
				Escribir "Ese elemento no existe en este plano.";
		FinSegun
		
		Escribir "¿Necesitas algo más para su invocación? (Si/No)";
		Leer decision;
	FinMientras
	
	// RESUMEN FINAL
	Si contador_elementos >= 5 Entonces
		Escribir "Has elegido todos los elementos... Interesante. Tu poder es absoluto.";
	SiNo
		Si contador_elementos > 0 Entonces
			Escribir "Has elegido los elementos (", elementos_elegidos, ") para la invocación de ", comandante, ".";
		SiNo
			Escribir "No has elegido ningún elemento. La invocación ha fallado.";
		FinSi
	FinSi
	
	Escribir "Buena suerte en tu viaje, Mago ", nombre, ". Que los planos te sean propicios.";

FinAlgoritmo