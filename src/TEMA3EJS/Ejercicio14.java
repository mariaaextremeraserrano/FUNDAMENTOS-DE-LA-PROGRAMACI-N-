package TEMA3EJS;
/*
 * EJERCICIO 14: Lectura de temperaturas hasta centinela
 *
 * Lee temperaturas enteras por teclado hasta que el usuario introduzca -999
 * (valor centinela que NO debe incluirse en los cálculos). Muestra cuántas
 * temperaturas válidas se introdujeron, la temperatura máxima y la mínima.
 * Si el primer número es -999, muestra "No se han introducido datos".
 *
 * Ejemplo. Entradas: 15, 22, -3, 18, -999
 * Salida esperada:
 *     Ejercicio 5
 *     Total: 4 | Máxima: 22 | Mínima: -3
 *
 * Más pruebas:
 *   Entradas: -999 -> No se han introducido datos
 *   Entradas: -10, -5, -20, -999 -> Total: 3 | Máxima: -5 | Mínima: -20
 *
 * Cómo se evalúa (sobre 10):
 *      2  Compila y detiene la lectura exactamente al leer -999
 *      2  No incluye -999 en el conteo ni en el mínimo
 *      3  Calcula correctamente máximo y mínimo (incluso si todos son negativos)
 *      2  Gestiona el caso de 0 datos introducidos
 *      1  Formato de salida exacto
 *
 * Criterios de evaluación de RA3 que trabaja: a, b, e, f
 */
import java.util.Scanner;

public class Ejercicio14 {
    public static void main(String[] args) {
        System.out.println("Ejercicio 15");
        final int CENTINELA = -999;
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce temperaturas (-999 para terminar):");
        int temp = sc.nextInt();

        if (temp == CENTINELA) {
            System.out.println("No se han introducido datos");
        } else {
            int total = 0;
            int max = temp;
            int min = temp;

            while (temp != CENTINELA) {
                total++;
                if (temp > max) {
                    max = temp;
                }
                if (temp < min) {
                    min = temp;
                }
                temp = sc.nextInt();
            }

            System.out.println("Total: " + total + " | Máxima: " + max + " | Mínima: " + min);
        }

        sc.close();
    }
}