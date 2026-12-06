package MisProyectosU4A2;

import java.util.Scanner;

public class VocalesConsonantes {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String entrada;
        char letra;

        System.out.println("--- DETECTOR DE VOCALES O CONSONANTES ---");
        System.out.println("El programa terminara cuando ingreses un espacio en blanco.");

        while (true) {
            System.out.print("Ingresa una letra: ");
            entrada = teclado.nextLine();

            // Verificar si el usuario ingreso un espacio para terminar el programa
            if (entrada.equals(" ")) {
                System.out.println("Programa terminado por el usuario.");
                break; // Rompe el ciclo while
            }

            // Validar que realmente sea una sola letra y no este vacio
            if (entrada.length() == 1) {
                letra = entrada.toLowerCase().charAt(0);

                // Verificar si es una letra valida del abecedario
                if (letra >= 'a' && letra <= 'z') {
                    // Validar si es una vocal
                    if (letra == 'a' || letra == 'e' || letra == 'i' || letra == 'o' || letra == 'u') {
                        System.out.println("Resultado: Es una VOCAL.");
                    } else {
                        System.out.println("Resultado: Es una CONSONANTE.");
                    }
                } else {
                    System.out.println("Error: No es una letra valida.");
                }
            } else {
                System.out.println("Error: Por favor ingresa solo un caracter a la vez.");
            }
            System.out.println(); // Espacio en blanco estetico
        }
    }
}