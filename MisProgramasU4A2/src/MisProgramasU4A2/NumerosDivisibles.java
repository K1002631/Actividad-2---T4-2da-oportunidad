package MisProgramasU4A2;

public class NumerosDivisibles {

    public static void main(String[] args) {
        System.out.println("--- NÚMEROS ENTRE 1 Y 100 DIVISIBLES POR 3 Y 5 ---");
        System.out.println("Los numeros encontrados son:");

        // Ciclo del 1 al 100
        for (int i = 1; i <= 100; i++) {
            // El operador % revisa si el residuo de la division es 0 (significa que es divisible)
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.print(i + " ");
            }
        }
        System.out.println(); // Salto de linea al final
    }
}