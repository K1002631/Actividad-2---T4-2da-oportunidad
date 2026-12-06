package MisProyectosU4A2;

import java.util.Scanner;

public class SecuenciaAritmetica {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int primerNumero, diferencia, maximo;
        int terminoActual;

        System.out.println("--- GENERAR SECUENCIA ARITMÉTICA ---");
        
        // Solicitar los tres datos iniciales al usuario
        System.out.print("Ingresa el primer numero de la secuencia: ");
        primerNumero = teclado.nextInt();
        
        System.out.print("Ingresa la diferencia (de cuanto en cuanto avanza): ");
        diferencia = teclado.nextInt();
        
        System.out.print("Ingresa el numero maximo limite: ");
        maximo = teclado.nextInt();

        System.out.println("\nLa secuencia generada es:");
        
        // Inicializamos nuestro término en el primer número proporcionado
        terminoActual = primerNumero;

        // Estructura do-while obligatoria para imprimir y avanzar
        do {
            // Imprimir el valor actual seguido de un espacio
            System.out.print(terminoActual + " ");
            
            // Sumar la diferencia para calcular el siguiente término
            terminoActual = terminoActual + diferencia;
            
        } while (terminoActual <= maximo); // Se repite mientras no pase el límite máximo

        System.out.println(); // Salto de linea final
    }
}