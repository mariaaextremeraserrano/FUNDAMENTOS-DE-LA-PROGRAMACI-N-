package TEMA3EJS;
/*
 * EJERCICIO 12: Tabla de multiplicar (sin múltiplos de 5)
 *
 * Pide un número entero y muestra su tabla de multiplicar del 1 al 10,
 * pero omitiendo aquellas líneas donde el multiplicador sea múltiplo de 5
 * (es decir, se salta el 5 y el 10).
 *
 * Ejemplo. Entrada: 3
 * Salida esperada:
 *     Ejercicio 2
 *     3 x 1 = 3
 *     3 x 2 = 6
 *     3 x 3 = 9
 *     3 x 4 = 12
 *     3 x 6 = 18
 *     3 x 7 = 21
 *     3 x 8 = 24
 *     3 x 9 = 27
 *
 * Más pruebas:
 *   Entrada: 0 -> Muestra 0 x 1 = 0 ... saltando 5 y 10
 *   Entrada: -2 -> Muestra -2 x 1 = -2 ... saltando 5 y 10
 *
 * Cómo se evalúa (sobre 10):
 *      2  Compila y lee el dato
 *      3  Recorre al menos del 1 al 10 con un bucle
 *      3  Omite correctamente los multiplicadores múltiplos de 5 (usando %)
 *      2  Formato "N x i = resultado" exacto
 *
 * Criterios de evaluación de RA3 que trabaja: a, b, c
 */
import java.util.Scanner;

public class Ejercicio11 {
    public static void main(String[] args) {
        System.out.println("Ejercicio 12");
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce un número:");
        int numero = sc.nextInt();
        for (int i = 1; i <= 10; i++) {
            if (i % 5 != 0) {
                System.out.println(numero + " x " + i + " = " + (numero * i));
            }
        }

        sc.close();
    }
}

        // TODO: bucle que imprima la multiplicación salvo si el índice es múltiplo de 5



