package MisProgramasU4A2;

import java.util.Scanner;

public class ContarLetras {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String palabra;
        int contadorA = 0;

        System.out.println("--- CONTAR LETRAS 'A' EN UNA PALABRA ---");
        System.out.print("Ingresa una palabra: ");
        palabra = teclado.nextLine().toLowerCase(); // Convertimos a minusculas para contar todas

        // Recorrer la palabra letra por letra
        for (int i = 0; i < palabra.length(); i++) {
            // Verificar si el caracter actual es la letra 'a'
            if (palabra.charAt(i) == 'a') {
                contadorA++;
            }
        }

        System.out.println("La letra 'a' aparece " + contadorA + " veces en la palabra.");
    }
}