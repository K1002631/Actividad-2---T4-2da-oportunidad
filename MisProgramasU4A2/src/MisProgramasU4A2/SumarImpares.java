package MisProyectosU4A2;

public class SumarImpares {

    public static void main(String[] args) {
        int suma = 0;

        // Ciclo for para recorrer los numeros del 1 al 100
        for (int i = 1; i <= 100; i++) {
            // Verificar si el numero actual es impar
            if (i % 2 != 0) {
                suma = suma + i; // Acumular la suma
            }
        }

        // Mostrar el resultado final obtenido
        System.out.println("La suma de los numeros impares del 1 al 100 es: " + suma);
    }
}