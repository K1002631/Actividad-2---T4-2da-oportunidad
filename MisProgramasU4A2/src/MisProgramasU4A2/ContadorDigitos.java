package MisProyectosU4A2;

import java.util.Scanner;

public class ContadorDigitos {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int numero, copiaNumero;
        int contador = 0;

        System.out.println("--- CONTADOR DE DÍGITOS ---");
        System.out.print("Ingresa un numero entero: ");
        numero = teclado.nextInt();

        // Guardar una copia para no perder el numero original
        copiaNumero = Math.abs(numero);

        // Caso especial si el numero es 0
        if (copiaNumero == 0) {
            contador = 1;
        } else {
            // Ciclo while para ir dividiendo el numero entre 10
            while (copiaNumero > 0) {
                copiaNumero = copiaNumero / 10;
                contador++; // Suma 1 por cada digito eliminado
            }
        }

        System.out.println("El numero " + numero + " tiene " + contador + " digitos.");
    }
}

