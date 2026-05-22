Proceso SaludoConDatos
    Definir nombre Como Caracter;
    Definir edad Como Entero;
    Definir es_estudiante Como Logico;
	
    Escribir "Introduce tu nombre:";
    Leer nombre;
	
    Escribir "Introduce tu edad:";
    Leer edad;
	
    Escribir "¿Eres estudiante? (Verdadero/Falso)";
    Leer es_estudiante;
	
    Si es_estudiante Entonces
        Escribir "Que bien.";
    SiNo
        Escribir "No? No quieres estudiar?";
    FinSi
	
	Si es_estudiante Entonces
		Escribir "Hola", nombre, ". Me alegra conocer a un nuevo alumno.";
		
	SiNo
		Escribir "Hola", nombre, ". Por que no eres estudiante?";
		
	FinSi
FinProceso