class Habitacion {
    void mostrar() {
        System.out.println("Esta es una habitación");
    }
}

class Casa {
    Habitacion habitacion;

    Casa() {
        habitacion = new Habitacion(); // se crea dentro de la clase
    }

    void mostrarCasa() {
        System.out.println("La casa tiene:");
        habitacion.mostrar();
    }
}

public class composicionUno {
    public static void main(String[] args) {

        Casa casa = new Casa();
        casa.mostrarCasa();

    }
}
