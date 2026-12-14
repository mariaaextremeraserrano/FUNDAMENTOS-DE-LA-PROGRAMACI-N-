package TEMA2EJS;

/*
 * EJERCICIO 2: Constantes y literales: precio con IVA
 *
 * Calcula cuánto IVA lleva un producto y cuánto cuesta al final. El IVA es
 * del 21 % y no debe cambiar nunca en el programa, así que va en una
 * constante (palabra final) escrita en MAYÚSCULAS.
 *
 * Ya tienes la constante. Declara el precio base (200.0), calcula el
 * importe del IVA y el precio final, y muéstralos.
 *
 * Al final del programa hay una línea comentada que intenta cambiar el
 * valor de la constante. Quítale las barras, intenta compilar y lee el
 * error. Apunta en otro comentario qué dice y vuelve a comentar la línea.
 *
 * Salida esperada:
 *     Ejercicio 2
 *     Precio base: 200.0
 *     IVA (21%): 42.0
 *     Precio final: 242.0
 *
 * Más pruebas:
 *   Cambiando el precio base a 10.0:
 *       Precio base: 10.0
 *       IVA (21%): 2.1
 *       Precio final: 12.1
 *   Cambiando el precio base a 0.0:
 *       Precio base: 0.0
 *       IVA (21%): 0.0
 *       Precio final: 0.0
 *
 * Nota: Con otros precios pueden salir decimales largos (0.1 + 0.2 no es
 *       exactamente 0.3 en un ordenador). Lo vemos más adelante.
 *
 * Cómo se evalúa (sobre 10):
 *      2  Compila y se ejecuta
 *      2  El IVA es una constante final y su nombre va en mayúsculas
 *      2  Los cálculos son correctos
 *      2  La salida coincide con el ejemplo
 *      1  Ha probado a reasignar la constante y apunta el error en un
 *         comentario
 *      1  Comentarios en el código
 *
 * Criterios de evaluación de RA1 que trabaja: e, f, g
 */
public class Ejercicio02 {
    public static void main(String[] args) {
        System.out.println("Ejercicio 2");

        //Declaramos las variables
        int precioBase = 600;
        double iva = 0.21;
        double precioFinal = 0;


        //Calculamos el IVA
        iva = precioBase * iva;

        //El IVA se lo sumamos al precio base
        precioFinal = precioBase + iva;

        //Imprimimos por pantalla el resultado
        System.out.println("Precio Base: " + precioBase);
        System.out.println("IVA (21%): " + iva);
        System.out.println("Precio final: " + precioFinal);






    }
}
