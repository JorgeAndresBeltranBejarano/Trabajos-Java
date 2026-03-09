class Estudiante {
    String nombre;

    Estudiante(String nombre) {
        this.nombre = nombre;
    }

    void mostrar() {
        System.out.println("Estudiante: " + nombre);
    }
}

class Universidad {
    String nombre;
    Estudiante estudiante;

    Universidad(String nombre, Estudiante estudiante) {
        this.nombre = nombre;
        this.estudiante = estudiante;
    }

    void mostrar() {
        System.out.println("Universidad: " + nombre);
        estudiante.mostrar();
    }
}

public class agregacionUno {
    public static void main(String[] args) {

        Estudiante e1 = new Estudiante("Carlos");

        Universidad u1 = new Universidad("Universidad Nacional", e1);

        u1.mostrar();
    }
}
