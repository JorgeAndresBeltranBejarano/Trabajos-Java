public class recordUno {

    public record Persona(String nombre, int edad) {}

    public static void main(String[] args) {

        Persona p1 = new Persona("Juan", 25);
        Persona p2 = new Persona("Maria", 30);

        System.out.println("Persona 1:");
        System.out.println("Nombre: " + p1.nombre());
        System.out.println("Edad: " + p1.edad());

        System.out.println("----------------");

        System.out.println("Persona 2:");
        System.out.println("Nombre: " + p2.nombre());
        System.out.println("Edad: " + p2.edad());
    }
}
