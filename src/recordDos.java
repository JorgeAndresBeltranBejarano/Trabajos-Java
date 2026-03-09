public class recordDos {

    public record Producto(String nombre, double precio) {}

    public static void main(String[] args) {

        Producto prod1 = new Producto("Laptop", 2500.50);
        Producto prod2 = new Producto("Mouse", 80.99);

        System.out.println("Producto 1:");
        System.out.println("Nombre: " + prod1.nombre());
        System.out.println("Precio: " + prod1.precio());

        System.out.println("----------------");

        System.out.println("Producto 2:");
        System.out.println("Nombre: " + prod2.nombre());
        System.out.println("Precio: " + prod2.precio());
    }
}
