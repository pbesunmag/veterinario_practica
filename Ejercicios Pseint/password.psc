Algoritmo password
    Definir contrasenaReal, intento Como caracter
    contrasenaReal <- "123456"
    
    Repetir
        Escribir "Ingrese su contraseña:"
        Leer intento
        
      
        Si intento <> contrasenaReal Entonces
            Escribir "Contraseña incorrecta..."
        FinSi
		
    Hasta Que intento = contrasenaReal
    

    Escribir "Contraseña correcta!"
    
FinAlgoritmo
