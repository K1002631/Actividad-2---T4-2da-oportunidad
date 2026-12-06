package MisProyectosU4A2;

import java.util.Scanner;

public class MediaPositivos {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        double numero;
        double suma = 0;
        int contador = 0;

        System.out.println("--- CALCULAR LA MEDIA DE NÚMEROS POSITIVOS ---");
        System.out.println("Ingresa numeros positivos. Pon un numero negativo para finalizar.");

        System.out.print("Ingresa un numero: ");
        numero = teclado.nextDouble();

        // Ciclo while que se ejecuta mientras el numero sea mayor o igual a 0
        while (numero >= 0) {
            suma = suma + numero; // Acumular la suma de los numeros
            contador++;           // Contar cuantos numeros llevamos
            
            System.out.print("Ingresa otro numero: ");
            numero = teclado.nextDouble();
        }

        // Mostrar el resultado si el usuario ingreso al menos un numero positivo
        System.out.println("\n--- RESULTADO FINAL ---");
        if (contador > 0) {
            double media = suma / contador;
            System.out.println("Cantidad de numeros positivos: " + contador);
            System.out.println("La media de los numeros es: " + media);
        } else {
            System.out.println("No se ingresaron numeros positivos para calcular la media.");
        }
    }
}