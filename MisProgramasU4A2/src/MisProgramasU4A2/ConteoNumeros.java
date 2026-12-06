package MisProgramasU4A2;

import java.util.Scanner;

public class ConteoNumeros {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int cantidad, numero;
        int mayoresCero = 0, menoresCero = 0, igualesCero = 0;

        System.out.println("--- CONTEO DE NÚMEROS ---");
        System.out.print("¿Cuantos numeros deseas ingresar?: ");
        cantidad = teclado.nextInt();

        // Ciclo for que se repite la cantidad de veces que el usuario pidio
        for (int i = 1; i <= cantidad; i++) {
            System.out.print("Ingresa el numero " + i + ": ");
            numero = teclado.nextInt();

            // Clasificar el numero ingresado
            if (numero > 0) {
                mayoresCero++;
            } else if (numero < 0) {
                menoresCero++;
            } else {
                igualesCero++;
            }
        }

        // Mostrar los resultados finales
        System.out.println("\n--- RESULTADO DE LOS CONTEOS ---");
        System.out.println("Numeros mayores que 0: " + mayoresCero);
        System.out.println("Numeros menores que 0: " + menoresCero);
        System.out.println("Numeros iguales a 0: " + igualesCero);
    }
}
