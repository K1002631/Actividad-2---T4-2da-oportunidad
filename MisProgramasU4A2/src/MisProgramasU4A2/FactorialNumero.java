package MisProgramasU4A2;

import java.util.Scanner;

public class FactorialNumero {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int numero;
        long factorial = 1; // Usamos long por si el resultado es muy grande

        System.out.println("--- CALCULAR EL FACTORIAL DE UN NÚMERO ---");
        System.out.print("Ingresa un numero entero positivo: ");
        numero = teclado.nextInt();

        // Validar que no sea negativo
        if (numero < 0) {
            System.out.println("Error: El numero debe ser mayor o igual a 0.");
        } else {
            // Ciclo for para multiplicar los numeros consecutivamente
            for (int i = 1; i <= numero; i++) {
                factorial = factorial * i;
            }
            System.out.println("El factorial de " + numero + " es: " + factorial);
        }
    }
}
