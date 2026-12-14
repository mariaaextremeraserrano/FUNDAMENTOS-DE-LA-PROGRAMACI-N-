package TEMA3EJS;
/*
 * EJERCICIO 18: Números perfectos en un rango
 *
 * Un número perfecto es un entero positivo que es igual a la suma de sus
 * divisores propios positivos (todos sus divisores excepto él mismo).
 * Por ejemplo, el 6 es perfecto porque sus divisores propios son 1, 2 y 3,
 * y 1 + 2 + 3 = 6.
 *
 * Pide un número entero límite N (mayor que 1) y muestra todos los números
 * perfectos que existen entre 1 y N (ambos incluidos). Si no hay ninguno en ese
 * rango, muestra "No hay números perfectos en el rango". Si N <= 1, muestra
 * "Límite inválido".
 *
 * Ejemplo. Entrada: 30
 * Salida esperada:
 *     Ejercicio 9
 *     Números perfectos hasta 30:
 *     6
 *     28
 *
 * Más pruebas:
 *   Entrada: 5 -> No hay números perfectos en el rango
 *   Entrada: 6 ->
 *       Números perfectos hasta 6:
 *       6
 *   Entrada: 1 -> Límite inválido
 *
 * Cómo se evalúa (sobre 10):
 *      2  Compila, lee N y valida N > 1
 *      3  Bucle externo recorre los candidatos desde 2 hasta N
 *      3  Bucle interno suma los divisores propios de cada candidato (reiniciando la suma)
 *      2  Gestiona correctamente el caso en el que no se encuentra ningún número perfecto
 *
 * Criterios de evaluación de RA3 que trabaja: a, b, e, f
 */
import java.util.Scanner;

public class Ejercicio18 {
    public static void main(String[] args) {
        System.out.println("Ejercicio 19");
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce un límite N (mayor que 1):");
        int n = sc.nextInt();

        if (n <= 1) {
            System.out.println("Límite inválido");
        } else {
            int encontrados = 0;

            for (int candidato = 2; candidato <= n; candidato++) {
                int suma = 0;
                for (int d = 1; d < candidato; d++) {
                    if (candidato % d == 0) {
                        suma += d;
                    }
                }
                if (suma == candidato) {
                    if (encontrados == 0) {
                        System.out.println("Números perfectos hasta " + n + ":");
                    }
                    System.out.println(candidato);
                    encontrados++;
                }
            }

            if (encontrados == 0) {
                System.out.println("No hay números perfectos en el rango");
            }
        }

        sc.close();
    }
}