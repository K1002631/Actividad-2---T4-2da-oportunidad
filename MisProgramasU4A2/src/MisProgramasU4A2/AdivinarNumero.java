package MisProyectosU4A2;

import java.util.Scanner;

public class AdivinarNumero {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        // Generar numero aleatorio entre 1 y 100
        int numeroSecreto = (int) (Math.random() * 100) + 1;
        int intento;

        System.out.println("--- JUEGO: ADIVINAR EL NÚMERO ---");
        System.out.println("Ya pense un numero entre 1 y 100. ¡Intenta adivinarlo!");

        // Ciclo do-while que se repite hasta que el intento sea igual al numero secreto
        do {
            System.out.print("Ingresa tu suposicion: ");
            intento = teclado.nextInt();

            if (intento > numeroSecreto) {
                System.out.println("Demasiado alto. ¡Intenta con uno mas chico!");
            } else if (intento < numeroSecreto) {
                System.out.println("Demasiado bajo. ¡Intenta con uno mas grande!");
            } else {
                System.out.println("¡Felicidades! Adivinaste el numero correctamente.");
            }
        } while (intento != numeroSecreto);
    }
}
