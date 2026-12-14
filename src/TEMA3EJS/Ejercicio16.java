package TEMA3EJS;/*
 * EJERCICIO 16: Comprobador de número primo
 *
 * Pide un número entero N y determina si es primo o no. Recuerda que un número
 * primo es un entero mayor que 1 que solo tiene dos divisores positivos: 1 y él mismo.
 * Cualquier número menor o igual a 1 NO es primo.
 *
 * Ejemplo. Entrada: 17
 * Salida esperada:
 *     Ejercicio 17
 *     17 es primo
 *
 * Más pruebas:
 *   Entrada: 1 -> 1 no es primo
 *   Entrada: 0 -> 0 no es primo
 *   Entrada: -5 -> -5 no es primo
 *   Entrada: 2 -> 2 es primo
 *   Entrada: 25 -> 25 no es primo
 *
 * Cómo se evalúa (sobre 10):
 *      2  Compila y lee el dato
 *      2  Descarta correctamente números <= 1
 *      4  Comprueba divisores mediante bucle y variable booleana (SIN USAR BREAK!!)
 *      2  Funciona con el caso límite 2
 *
 * Criterios de evaluación de RA3 que trabaja: a, b, e, f
 */
import java.util.Scanner;

public class Ejercicio16 {
    public static void main(String[] args) {
        System.out.println("Ejercicio 17");
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce un número entero:");
        int n = sc.nextInt();

        boolean esPrimo = true;

        if (n <= 1) {
            esPrimo = false;
        } else {
            int i = 2;
            while (i * i <= n && esPrimo) {
                if (n % i == 0) {
                    esPrimo = false;
                }
                i++;
            }
        }

        if (esPrimo) {
            System.out.println(n + " es primo");
        } else {
            System.out.println(n + " no es primo");
        }

        sc.close();
    }
}