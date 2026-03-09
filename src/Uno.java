import java.util.ArrayList;

import java.util.ArrayList;

public class Uno {
    public static void main(String[] args) {

        // Crear el ArrayList
        ArrayList<String> frutas = new ArrayList<>();

        // Agregar elementos
        frutas.add("Manzana");
        frutas.add("Banano");
        frutas.add("Naranja");
        frutas.add("Mango");

        // Mostrar toda la lista
        System.out.println("Lista completa:");
        System.out.println(frutas);

        // Mostrar un elemento específico
        System.out.println("Primer elemento:");
        System.out.println(frutas.get(0));

        // Recorrer el ArrayList
        System.out.println("Recorriendo la lista:");
        for (int i = 0; i < frutas.size(); i++) {
            System.out.println(frutas.get(i));
        }

        // Eliminar un elemento
        frutas.remove("Banano");

        // Mostrar lista después de eliminar
        System.out.println("Lista después de eliminar Banano:");
        System.out.println(frutas);
    }
}
