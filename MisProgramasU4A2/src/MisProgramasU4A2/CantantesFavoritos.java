package MisProyectosU4A2;

import java.util.Scanner;

public class CantantesFavoritos {

    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        String cantante;
        String listaCantantes = ""; // Aqui iremos acumulando la lista en texto

        System.out.println("--- REGISTRO DE CANTANTES FAVORITOS ---");
        System.out.println("Escribe la palabra 'pato' cuando desees terminar.\n");

        // Ciclo infinito que se rompe cuando pongan "pato"
        while (true) {
            System.out.print("Ingresa el nombre de un cantante: ");
            cantante = teclado.nextLine();

            // .equalsIgnoreCase sirve para validar la palabra sin importar mayusculas o minusculas
            if (cantante.equalsIgnoreCase("pato")) {
                break; // Rompe el ciclo e ignora la palabra pato
            }

            // Acumulamos el cantante en nuestra lista con un salto de linea (\n)
            listaCantantes = listaCantantes + "- " + cantante + "\n";
        }

        // Mostrar la lista final
        System.out.println("\n--- LISTA DE CANTANTES INGRESADOS ---");
        if (listaCantantes.equals("")) {
            System.out.println("No ingresaste ningun cantante.");
        } else {
            System.out.print(listaCantantes);
        }
    }
}