Algoritmo mayorida_edad_jubilado
    
    Definir edad Como Entero
    Escribir "Indicame tu edad."
    Leer edad
    
    Si edad >= 66 Entonces
        Escribir "Eres Jubilado"
    SiNo 
        Si edad >= 18 Entonces
            Escribir "Eres mayor de edad"
        SiNo
            Escribir "Eres menor de edad"
        FinSi
    FinSi
    
FinAlgoritmo