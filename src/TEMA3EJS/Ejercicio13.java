
/*
 * EJERCICIO 13: Validación de calificación
 *
 * Pide al usuario una nota entera entre 0 y 10 (ambos inclusive). Mientras el
 * usuario introduzca un valor fuera de ese rango, debe mostrar "Nota incorrecta.
 * Inténtalo de nuevo:" y volver a pedirla. Al final mostrará la nota válida y
 * el número de intentos fallidos que hubo.
 *
 * Ejemplo. Entradas: -1, 12, 7
 * Salida esperada:
 *     Ejercicio 14
 *     Introduce una nota (0-10):
 *     Nota incorrecta. Inténtalo de nuevo:
 *     Nota incorrecta. Inténtalo de nuevo:
 *     Nota válida: 7 (Intentos fallidos: 2)
 *
 * Más pruebas:
 *   Entrada: 10 -> Nota válida: 10 (Intentos fallidos: 0)
 *   Entrada: 0 -> Nota válida: 0 (Intentos fallidos: 0)
 *
 * Cómo se evalúa (sobre 10):
 *      2  Compila
 *      3  Condición de rango (nota < 0 || nota > 10) correcta
 *      3  Cuenta exactamente los intentos fallidos (sin contar el acierto)
 *      2  Formato de salida exacto
 *
 * Criterios de evaluación de RA3 que trabaja: a, b, e
 */
import java.util.Scanner;

    public static void main(String[] args) {
        System.out.println("Ejercicio 14");
        Scanner sc = new Scanner(System.in);
        int nota;
        int fallidos = 0;

        System.out.println("Introduce una nota (0-10):");
        nota = sc.nextInt();

        while (nota < 0 || nota > 10) {
            fallidos++;
            System.out.println("Nota incorrecta. Inténtalo de nuevo:");
            nota = sc.nextInt();
        }

        System.out.println("Nota válida: " + nota + " (Intentos fallidos: " + fallidos + ")");

        sc.close();
    }
