package MisProyectosU4A2;

import java.util.Scanner;

public class ContadorImpares {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int limite;
        int i = 1; // Inicializar nuestro contador en 1

        System.out.println("--- CONTADOR DE NÚMEROS IMPARES ---");
        System.out.print("Ingresa un numero entero positivo: ");
        limite = teclado.nextInt();

        if (limite < 1) {
            System.out.println("Error: Por favor ingresa un numero mayor o igual a 1.");
        } else {
            System.out.println("Los numeros impares desde 1 hasta " + limite + " son:");
            
            // Ciclo do-while obligatorio
            do {
                // Si el residuo de dividir entre 2 no es 0, significa que es impar
                if (i % 2 != 0) {
                    System.out.print(i + " ");
                }
                i++; // Avanzar al siguiente numero
            } while (i <= limite);
            
            System.out.println(); // Salto de linea final
        }
    }
}