package MisProyectosU4A2;

import java.util.Scanner;

public class SecuenciaCuadrados {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int limite;

        System.out.println("--- GENERAR SECUENCIA DE CUADRADOS ---");
        System.out.print("Ingresa un numero entero positivo: ");
        limite = teclado.nextInt();

        if (limite < 1) {
            System.out.println("Error: El numero debe ser mayor o igual a 1.");
        } else {
            System.out.println("La secuencia de cuadrados es:");
            
            // Ciclo para recorrer desde 1 hasta el numero ingresado
            for (int i = 1; i <= limite; i++) {
                int cuadrado = i * i;
                System.out.println("El cuadrado de " + i + " es: " + cuadrado);
            }
        }
    }
}