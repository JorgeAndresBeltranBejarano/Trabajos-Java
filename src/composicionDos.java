class Motor {
    void encender() {
        System.out.println("El motor está encendido");
    }
}

class Auto {
    Motor motor;

    Auto() {
        motor = new Motor(); // el motor pertenece al auto
    }

    void arrancar() {
        System.out.println("El auto arranca");
        motor.encender();
    }
}

public class composicionDos {
    public static void main(String[] args) {

        Auto auto = new Auto();
        auto.arrancar();

    }
}
