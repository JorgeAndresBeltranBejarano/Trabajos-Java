public class recordTres {

    public record Estudiante(String nombre, String carrera, int semestre) {}

    public static void main(String[] args) {

        Estudiante e1 = new Estudiante("Carlos", "Ingenieria", 4);
        Estudiante e2 = new Estudiante("Ana", "Medicina", 2);

        System.out.println("Estudiante 1:");
        System.out.println("Nombre: " + e1.nombre());
        System.out.println("Carrera: " + e1.carrera());
        System.out.println("Semestre: " + e1.semestre());

        System.out.println("----------------");

        System.out.println("Estudiante 2:");
        System.out.println("Nombre: " + e2.nombre());
        System.out.println("Carrera: " + e2.carrera());
        System.out.println("Semestre: " + e2.semestre());
    }
}
