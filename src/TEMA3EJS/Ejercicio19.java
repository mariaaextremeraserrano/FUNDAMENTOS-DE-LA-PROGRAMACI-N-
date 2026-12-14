package TEMA3EJS;
/*
 * EJERCICIO 19: Descomposición en factores primos
 *
 * Pide un número entero mayor que 1 y muestra su descomposición en factores
 * primos separados por " x ". Si el número es <= 1, muestra "Número inválido".
 *
 * Pista: Empieza probando con divisor = 2. Mientras el número sea divisible
 * por ese divisor, imprímelo y divide el número entre él. Cuando ya no sea
 * divisible, incrementa el divisor en 1 y repite hasta que el número llegue a 1.
 *
 * Ejemplo. Entrada: 60
 * Salida esperada:
 *     Ejercicio 10
 *     60 = 2 x 2 x 3 x 5
 *
 * Más pruebas:
 *   Entrada: 13 -> 13 = 13
 *   Entrada: 12 -> 12 = 2 x 2 x 3
 *   Entrada: 1 -> Número inválido
 *
 * Cómo se evalúa (sobre 10):
 *      2  Compila, lee el número y valida n > 1
 *      4  Calcula todos los factores primos correctamente en orden ascendente
 *      2  El bucle termina limpiamente cuando el cociente llega a 1
 *      2  Formatea exactamente "N = f1 x f2 x ..." sin una "x" sobrante al final
 *
 * Criterios de evaluación de RA3 que trabaja: a, b, e, f, g
 */
import java.util.Scanner;

public class Ejercicio19 {
    public static void main(String[] args) {
        System.out.println("Ejercicio 20");
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce un entero mayor que 1:");
        int n = sc.nextInt();

        if (n <= 1) {
            System.out.println("Número inválido");
        } else {
            int numero = n;
            int divisor = 2;
            boolean primero = true;

            System.out.print(n + " = ");

            while (numero > 1) {
                if (numero % divisor == 0) {
                    if (!primero) {
                        System.out.print(" x ");
                    }
                    System.out.print(divisor);
                    primero = false;
                    numero = numero / divisor;
                } else {
                    divisor++;
                }
            }
            System.out.println();
        }

        sc.close();
    }
}