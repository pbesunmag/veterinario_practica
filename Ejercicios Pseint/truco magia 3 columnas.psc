Algoritmo Truco_Magia_Poker
    Definir c1, c2, c3, c4, c5, c6, c7, c8, c9 Como Texto
    Definir aux1, aux2, aux3, aux4, aux5, aux6, aux7, aux8, aux9 Como Texto
    Definir columna Como Entero
    
    // Asignamos las 9 cartas de póker iniciales
    c1 <- "As de Picas"
    c2 <- "Rey de Corazones"
    c3 <- "10 de Tréboles"
    c4 <- "Reina de Diamantes"
    c5 <- "Jota de Picas"
    c6 <- "8 de Corazones"
    c7 <- "As de Tréboles"
    c8 <- "7 de Diamantes"
    c9 <- "King de Picas"
    
    Escribir "=== EL TEMPLO DE LA ILUSIÓN: VERSIÓN PÓKER ==="
    Escribir "Mira estas 9 cartas y piensa en UNA de ellas en secreto:"
    Escribir "-> ", c1, " | ", c2, " | ", c3
    Escribir "-> ", c4, " | ", c5, " | ", c6
    Escribir "-> ", c7, " | ", c8, " | ", c9
    Escribir "Pulsa Enter cuando la tengas en mente..."
    Esperar Tecla
    Limpiar Pantalla
    
    // --- PRIMER REPARTO ---
    Escribir "Repartiendo cartas..."
    Escribir "Columna 1: [", c1, "] [", c4, "] [", c7, "]"
    Escribir "Columna 2: [", c2, "] [", c5, "] [", c8, "]"
    Escribir "Columna 3: [", c3, "] [", c6, "] [", c9, "]"
    Escribir "¿En qué columna está tu carta? (1, 2 o 3):"
    Leer columna
    
    // RECOGIDA 1: La elegida va al centro
    Segun columna Hacer
        1:
            aux1<-c2; aux2<-c5; aux3<-c8; aux4<-c1; aux5<-c4; aux6<-c7; aux7<-c3; aux8<-c6; aux9<-c9
        2:
            aux1<-c1; aux2<-c4; aux3<-c7; aux4<-c2; aux5<-c5; aux6<-c8; aux7<-c3; aux8<-c6; aux9<-c9
        3:
            aux1<-c1; aux2<-c4; aux3<-c7; aux4<-c3; aux5<-c6; aux6<-c9; aux7<-c2; aux8<-c5; aux9<-c8
    FinSegun
    
    c1<-aux1; c2<-aux2; c3<-aux3; c4<-aux4; c5<-aux5; c6<-aux6; c7<-aux7; c8<-aux8; c9<-aux9
    Limpiar Pantalla
    
    // --- SEGUNDO REPARTO ---
    Escribir "Segunda y última mezcla mística..."
    Escribir "Columna 1: [", c1, "] [", c4, "] [", c7, "]"
    Escribir "Columna 2: [", c2, "] [", c5, "] [", c8, "]"
    Escribir "Columna 3: [", c3, "] [", c6, "] [", c9, "]"
    Escribir "¿En qué columna se encuentra ahora? (1, 2 o 3):"
    Leer columna
    
    // RECOGIDA 2: La columna elegida vuelve al centro
    Segun columna Hacer
        1:
            aux1<-c2; aux2<-c5; aux3<-c8; aux4<-c1; aux5<-c4; aux6<-c7; aux7<-c3; aux8<-c6; aux9<-c9
        2:
            aux1<-c1; aux2<-c4; aux3<-c7; aux4<-c2; aux5<-c5; aux6<-c8; aux7<-c3; aux8<-c6; aux9<-c9
        3:
            aux1<-c1; aux2<-c4; aux3<-c7; aux4<-c3; aux5<-c6; aux6<-c9; aux7<-c2; aux8<-c5; aux9<-c8
    FinSegun
    
    c1<-aux1; c2<-aux2; c3<-aux3; c4<-aux4; c5<-aux5; c6<-aux6; c7<-aux7; c8<-aux8; c9<-aux9
    Limpiar Pantalla
    
    // --- REVELACIÓN ---
    Escribir "Conectando con tu mente..."
    Escribir "Leyendo tus pensamientos..."
    Escribir "------------------------------------------------"
    // La carta elegida termina siempre en c5
    Escribir "¡¡Tu carta pensada es el ", c5, "!!"
    Escribir "------------------------------------------------"
FinAlgoritmo