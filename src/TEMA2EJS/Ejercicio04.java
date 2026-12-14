package TEMA2EJS;

/*
 * EJERCICIO 4: Operaciones aritméticas básicas
 *
 * Con dos enteros, a = 17 y b = 5, muestra el resultado de la suma, la
 * resta, la multiplicación, la división entera, la división con decimales y
 * el resto.
 *
 * Ojo con la división: 17 / 5 entre enteros da 3. Para que salga 3.4 hay
 * que conseguir que alguno de los dos operandos sea decimal.
 *
 * Salida esperada:
 *     Ejercicio 4
 *     Suma: 22
 *     Resta: 12
 *     Multiplicacion: 85
 *     Division entera: 3
 *     Division real: 3.4
 *     Resto: 2
 *
 * Más pruebas (no repito la línea "Ejercicio 4"):
 *   Cambiando los valores a a = 20 y b = 6:
 *       Suma: 26
 *       Resta: 14
 *       Multiplicacion: 120
 *       Division entera: 3
 *       Division real: 3.3333333333333335
 *       Resto: 2
 *   Con a = 3 y b = 8:
 *       Suma: 11
 *       Resta: -5
 *       Multiplicacion: 24
 *       Division entera: 0
 *       Division real: 0.375
 *       Resto: 3
 *   Con a = -17 y b = 5 (mira el signo del resto):
 *       Suma: -12
 *       Resta: -22
 *       Multiplicacion: -85
 *       Division entera: -3
 *       Division real: -3.4
 *       Resto: -2
 *
 * Cómo se evalúa (sobre 10):
 *      2  Compila y se ejecuta
 *      3  Suma, resta, multiplicación, división entera y resto correctos
 *      2  La división real da 3.4 y no 3
 *      1  La salida tiene el formato del ejemplo
 *      1  Sigue funcionando al cambiar a y b por otros valores
 *      1  Comentarios en el código
 *
 * Criterios de evaluación de RA1 que trabaja: e, g
 */
public class Ejercicio04 {
    public static void main(String[] args) {
        System.out.println("Ejercicio 4");

        //Declaramos la variables
        int a = 17;
        int b = 5;
        int suma = 0;
        int resta = 0;
        int multiplicacion = 0;
        int divisionEntera = 0;
        double divisionCondecimales = 0;
        int restoDeLaDivision = 0;
        // Hacemos la operacion aritmetica suma
         suma = a + b;

        // Hacemos la operacion aritmetica resta
        resta = a + b;

        // Hacemos la operacion aritmetica multiplicacion
        multiplicacion = a * b;

        // Hacemos la operacion aritmetica division entera
        divisionEntera = a / b;

        // Hacemos la operacion aritmetica division con decimales
        divisionCondecimales =  (double) a / b; // Para que solo esa variable cambie a decimales y el resto se quede igual se expresa asi

        // Hacemos la operacion aritmetica resto de la division
        restoDeLaDivision = a % b;


        //Imprimo los resultados por pantalla
        System.out.println("Suma: " + suma);
        System.out.println("Resta: " + resta);
        System.out.println("Multiplicación: " + multiplicacion);
        System.out.println("Division entera: " + divisionEntera);
        System.out.println("Division real: " + divisionCondecimales);
        System.out.println("Resto: " + restoDeLaDivision);




























        // TODO: suma
        // TODO: resta
        // TODO: multiplicacion
        // TODO: division entera
        // TODO: division con decimales (piensa como hacer que no se pierdan)
        // TODO: resto de la division
    }
}
