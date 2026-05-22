Algoritmo restaurante
    Definir eleccion Como Caracter
    Definir opcionValida Como Logico 
    
    opcionValida <- Falso
    
    Repetir
        Escribir "Bienvenido al Restaurante HAB. ¿Qué desea? (Carne/Pescado/Verdura)"
        Leer eleccion
        
 
        Segun Mayusculas(eleccion) Hacer
            "CARNE":
                Escribir "Nuestra carne es excelente. Le sugerimos que lo acompañe con una copa de nuestro vino tinto."
                opcionValida <- Verdadero 
            "PESCADO":
                Escribir "El pescado es fresco. Combina muy bién con una copa de vino blanco."
                opcionValida <- Verdadero 
            "VERDURA":
                Escribir "Muy saludable. Para la verdura nada mejor que un vaso de agua."
                opcionValida <- Verdadero 
                
            De Otro Modo:
                Escribir "Lo sentimos. No disponemos de eso."
                
        FinSegun
        
      
        
    Hasta Que opcionValida = Verdadero
	
	Escribir "Que aproveche!" 
    
FinAlgoritmo