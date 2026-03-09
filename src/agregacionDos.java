class Profesor {
    String nombre;

    Profesor(String nombre) {
        this.nombre = nombre;
    }

    void mostrar() {
        System.out.println("Profesor: " + nombre);
    }
}

class Departamento {
    String nombre;
    Profesor profesor;

    Departamento(String nombre, Profesor profesor) {
        this.nombre = nombre;
        this.profesor = profesor;
    }

    void mostrar() {
        System.out.println("Departamento: " + nombre);
        profesor.mostrar();
    }
}

public class agregacionDos {
    public static void main(String[] args) {

        Profesor p1 = new Profesor("Ana");

        Departamento d1 = new Departamento("Matemáticas", p1);

        d1.mostrar();
    }
}
