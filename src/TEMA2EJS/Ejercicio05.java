package TEMA2EJS;

/*
 * EJERCICIO 5: Intercambio de dos variables
 *
 * Tienes dos variables, a y b, con los valores 10 y 25. Haz que
 * intercambien sus valores y muéstralos antes y después.
 *
 * Para nota: vuelve a intercambiarlos, esta vez sin variable auxiliar,
 * usando solo sumas y restas.
 *
 *
 * Cómo se evalúa (sobre 10):
 *      2  Compila y se ejecuta
 *      3  El intercambio con variable auxiliar es correcto
 *      3  El intercambio sin auxiliar es correcto (con a = 3 y b = -7
 *         también)
 *      1  Explica en un comentario por qué a = b; b = a; no sirve
 *      1  Salida con el formato del ejemplo
 *
 * Criterios de evaluación de RA1 que trabaja: e, g
 */
public class Ejercicio05 {
    public static void main(String[] args) {
        System.out.println("Ejercicio 5");

        int a = 10;
        int b = 25;
        System.out.println("Antes: a = " + a + ", b = " + b);

        // TODO: intercambia los valores con una variable auxiliar
        int aux = a;
        a = b;
        b = aux;
        System.out.println("Despues: a = " + a + ", b = " + b);

        // TODO (para nota): vuelve a intercambiarlos sin variable auxiliar
        a = a + b;
        b= a - b;
        a= a -b;
        System.out.println("Otra vez: a = " + a + ", b = " + b);

    }
    /*
    Se pone a = b porque previamente hemos guardado el valor original de a en aux.
    Como a ya está a salvo en aux, podemos sobrescribir a con el valor de b sin perder su dato inicial;
    después asignamos b = aux para que b reciba el valor antiguo de a.
    Si pusiéramos b = a sin guardar antes b (o si hiciéramos a = b; b = a; sin aux), perderíamos uno de los valores originales al sobrescribirlo.
     */


}
