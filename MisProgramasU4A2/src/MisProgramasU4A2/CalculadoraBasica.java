package MisProyectosU4A2;

import java.util.Scanner;

public class CalculadoraBasica {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double num1, num2, resultado;
        int opcion;
        char continuar;

        // Ciclo principal para repetir la calculadora
        do {
            System.out.println("--- CALCULADORA BÁSICA ---");
            System.out.println("1. Suma");
            System.out.println("2. Resta");
            System.out.println("3. Multiplicacion");
            System.out.println("4. Division");
            System.out.print("Elige una opcion (1-4): ");
            opcion = teclado.nextInt();

            // Pedir los dos numeros para realizar la operacion
            System.out.print("Ingresa el primer numero: ");
            num1 = teclado.nextDouble();
            System.out.print("Ingresa el segundo numero: ");
            num2 = teclado.nextDouble();

            // Evaluar la opcion seleccionada
            switch (opcion) {
                case 1:
                    resultado = num1 + num2;
                    System.out.println("Resultado de la suma: " + resultado);
                    break;
                case 2:
                    resultado = num1 - num2;
                    System.out.println("Resultado de la resta: " + resultado);
                    break;
                case 3:
                    resultado = num1 * num2;
                    System.out.println("Resultado de la multiplicacion: " + resultado);
                    break;
                case 4:
                    // Validar division por cero
                    if (num2 == 0) {
                        System.out.println("Error: No se puede dividir entre cero.");
                    } else {
                        resultado = num1 / num2;
                        System.out.println("Resultado de la division: " + resultado);
                    }
                    break;
                default:
                    System.out.println("Opcion invalida.");
                    break;
            }

            // Preguntar si desea continuar haciendo mas operaciones
            System.out.print("\n¿Deseas realizar otra operacion? (s/n): ");
            continuar = teclado.next().toLowerCase().charAt(0);
            System.out.println(); // Espacio estetico

        } while (continuar == 's');

        System.out.println("Programa finalizado. ¡Gracias!");
    }
}