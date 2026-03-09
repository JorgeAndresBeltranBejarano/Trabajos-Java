import java.util.Scanner;
import java.util.Random;

public class Dos{

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        int numeroSecreto = random.nextInt(100) + 1; // número entre 1 y 100
        int intento = 0;
        int intentos = 0;

        System.out.println("🎮 Bienvenido al juego Adivina el Número");
        System.out.println("Estoy pensando en un número entre 1 y 100");

        while (intento != numeroSecreto) {

            System.out.print("Ingresa tu número: ");
            intento = scanner.nextInt();
            intentos++;

            if (intento < numeroSecreto) {
                System.out.println("El número es mayor ⬆️");
            }
            else if (intento > numeroSecreto) {
                System.out.println("El número es menor ⬇️");
            }
            else {
                System.out.println("🎉 ¡Correcto! Adivinaste el número.");
                System.out.println("Intentos usados: " + intentos);
            }
        }

        scanner.close();
    }
}
