package TEMA2EJS;/*
 * EJERCICIO 6: Primera lectura por teclado
 *
 * Primer programa que habla con el usuario. Pide el nombre (una sola
 * palabra) y la edad, y muestra un saludo, la edad que se tendrá en el
 * próximo cumpleaños y el año aproximado de nacimiento.
 *
 * El año actual (2026) va en una constante; no lo escribas a mano dentro de
 * la resta.
 *
 * Ejemplo. Entrada: Marta 19
 * Salida esperada:
 *     Ejercicio 6
 *     Hola, Marta
 *     Edad: 19
 *     Edad el proximo cumple: 20
 *     Nacimiento aproximado: 2007
 *
 * Más pruebas (no repito la línea "Ejercicio 6"):
 *   Entrada: Pablo 31
 *       Hola, Pablo
 *       Edad: 31
 *       Edad el proximo cumple: 32
 *       Nacimiento aproximado: 1995
 *   Entrada: Lucia 0
 *       Hola, Lucia
 *       Edad: 0
 *       Edad el proximo cumple: 1
 *       Nacimiento aproximado: 2026
 *
 * Nota: Scanner se importa arriba del todo. sc.next() lee una palabra y
 *       sc.nextInt() un entero.
 *
 * Nota: Si escribes letras donde se espera un número el programa se para
 *       con un error (excepción). De momento es normal; eso se trata en la
 *       UD06.
 *
 * Cómo se evalúa (sobre 10):
 *      2  Compila y lee los dos datos
 *      2  La salida es correcta con los ejemplos
 *      2  Tipos adecuados: String para el nombre, int para la edad
 *      2  Usa la constante ANIO_ACTUAL y no el 2026 escrito a mano
 *      1  Los paréntesis de (edad + 1) están bien puestos
 *      1  Comentarios en el código
 *
 * Criterios de evaluación de RA1 que trabaja: d, e, f
 */
import java.util.Scanner;

public class Ejercicio06 {
    public static void main(String[] args) {
        System.out.println("Ejercicio 6");
        Scanner sc = new Scanner(System.in);
        //Declaramos las variables
        final int ANIO_ACTUAL = 2026;
        String nombre;
       //Ponemos el tipo de scanner para cada dato y la formula de fecha de nacimiento
        nombre = sc.next();
        int edad = sc.nextInt();
        int nacimientoaproximado = ANIO_ACTUAL - edad;
        //Resultados que se imprimen en pantalla
        System.out.println("Hola ," + nombre);
        System.out.println(" Edad : " + edad);
        System.out.println("Edad en el proximo cumple: " + (edad +1));
        System.out.println("Nacimiento aproximado: " +nacimientoaproximado);





        sc.close();
    }
}
