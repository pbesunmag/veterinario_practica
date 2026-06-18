public class ControlVolumen {
    private ControlVolumen() {
    }

    public static int volumenActual = 50;

    public static int SubirVolumen(){
        if (volumenActual < 100){
            volumenActual += 10;
        }

        System.out.println("Volumen actual " + volumenActual + "%");
        System.out.println();
        return volumenActual;
    }

    public static int BajarVolumen() {
        if (volumenActual > 0) {
            volumenActual -= 10;
        }
        System.out.println("Volumen actual " + volumenActual + "%");
        System.out.println();
        return volumenActual;
    }

    public static int Silenciar(){
        volumenActual = 0;
        System.out.println("Volumen actual " + volumenActual + "%");
        System.out.println();
        return volumenActual;
    }

    public static int VolumenMax (){
        volumenActual = 100;
        System.out.println("Volumen actual " + volumenActual + "%");
        System.out.println();
        return volumenActual;
    }
}


