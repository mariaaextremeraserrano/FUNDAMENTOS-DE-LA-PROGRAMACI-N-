package TEMA2EJS;/*
 * EJERCICIO 10: Días totales a años, meses y días (Calendario comercial)
 *
 * Pide un número total de días y muestra a cuántos años, meses y días
 * equivale. Para simplificar y evitar años bisiestos o meses de distinta
 * duración, usaremos el estándar comercial: 1 año = 360 días y 1 mes = 30 días.
 *
 * Se resuelve solo con la división entera y el resto. Piensa primero
 * cuántos años completos caben, qué días sobran, y de lo que sobra cuántos
 * meses completos caben.
 *
 * Las constantes del programa ya están puestas para que no haya números
 * sueltos en las operaciones.
 *
 * Ejemplo. Entrada: 400
 * Salida esperada:
 *     Ejercicio 10
 *     Equivalencia: 1 años, 1 meses y 10 días
 *
 * Más pruebas:
 *   Entrada: 29
 *       Equivalencia: 0 años, 0 meses y 29 días
 *   Entrada: 360
 *       Equivalencia: 1 años, 0 meses y 0 días
 *   Entrada: 755
 *       Equivalencia: 2 años, 1 meses y 5 días
 *   Entrada: 0
 *       Equivalencia: 0 años, 0 meses y 0 días
 *
 * Cómo se evalúa (sobre 10):
 *      2  Compila y lee el dato
 *      3  Años, meses y días correctos
 *      2  Usa / y % (sin restas a mano ni números sueltos)
 *      1  Usa las constantes en lugar de 360 y 30
 *      1  La salida tiene el formato pedido
 *      1  Funciona con 0, 29 y con más de un año
 *
 * Criterios de evaluación de RA1 que trabaja: f, g
 */
import java.util.Scanner;

public class Ejercicio09 {
    public static void main(String[] args) {
        System.out.println("Ejercicio 9 Extra");

        final int DIAS_POR_ANIO = 360;
        final int DIAS_POR_MES = 30;
        Scanner sc = new Scanner(System.in);
        int diasTotales = sc.nextInt();

        int años = diasTotales / 360;
        int diasRestantes = diasTotales % 360;
        int  meses = diasRestantes / 30;
        int dias = diasRestantes;

        System.out.println("Equivalencia: " + años + " años , " + meses + " meses" +" y " + dias + " dias");
        // TODO: calcula años, meses y días con / y % (puedes usar una variable "diasRestantes" intermedia)
        // TODO: muestra "Equivalencia: X años, Y meses y Z días"

        sc.close();
    }
}