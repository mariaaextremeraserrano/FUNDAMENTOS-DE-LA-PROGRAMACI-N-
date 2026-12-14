package TEMA2EJS;/*
 * EJERCICIO 03: Múltiplos y última cifra
 *
 * Lee un número entero positivo y muestra: si es par, si es múltiplo de 3,
 * si es múltiplo de 5, si es múltiplo de 15, su última cifra y el número
 * sin su última cifra.
 *
 * Todo se hace con % y /. Para el múltiplo de 15 no repitas cuentas: ya
 * tienes calculados los otros dos booleanos.
 *
 * Ejemplo. Entrada: 135
 * Salida esperada:
 *     Ejercicio 17
 *     Es par: false
 *     Multiplo de 3: true
 *     Multiplo de 5: true
 *     Multiplo de 15: true
 *     Ultima cifra: 5
 *     Sin la ultima cifra: 13
 *
 * Más pruebas (no repito la línea "Ejercicio 17"):
 *   Entrada: 48
 *       Es par: true
 *       Multiplo de 3: true
 *       Multiplo de 5: false
 *       Multiplo de 15: false
 *       Ultima cifra: 8
 *       Sin la ultima cifra: 4
 *   Entrada: 0 (El cero)
 *       Es par: true
 *       Multiplo de 3: true
 *       Multiplo de 5: true
 *       Multiplo de 15: true
 *       Ultima cifra: 0
 *       Sin la ultima cifra: 0
 *   Entrada: 7 (Una sola cifra)
 *       Es par: false
 *       Multiplo de 3: false
 *       Multiplo de 5: false
 *       Multiplo de 15: false
 *       Ultima cifra: 7
 *       Sin la ultima cifra: 0
 *   Entrada: 100
 *       Es par: true
 *       Multiplo de 3: false
 *       Multiplo de 5: true
 *       Multiplo de 15: false
 *       Ultima cifra: 0
 *       Sin la ultima cifra: 10
 *
 * Cómo se evalúa (sobre 10):
 *      2  Compila y lee el entero
 *      3  Par, múltiplo de 3 y múltiplo de 5 correctos
 *      1  El múltiplo de 15 reutiliza los otros dos con &&
 *      2  Última cifra y número sin la última cifra
 *      1  Funciona con 0 y con una sola cifra
 *      1  Comentarios en el código
 *
 * Criterios de evaluación de RA1 que trabaja: g
 */

import java.util.Scanner;

public class Ejercicio03 {
    public static void main(String[] args) {
        System.out.println("Ejercicio 03");

        Scanner sc = new Scanner(System.in);

        //Lee el numero entero positivo
        System.out.println("Introduce un numero: ");
        int numero = sc.nextInt();
        System.out.println("Tu numero es :" + numero);

        //Poner ifs(bucles) para saber si es par
        if (numero % 2 == 0) {
            System.out.println("Es par: true ");
        }else{
            System.out.println("Es impar: false ");
        }

        //Poner ifs(bucles para saber si es multiplo de 3
        if(numero % 3 == 0){

            System.out.println("Es multiplo de 3: true");

        }else{
            System.out.println("Es multiplo de 3: false");
        }

        //Poner ifs(bucles) para saber si es multiplo de 5
        if(numero % 5 == 0){

            System.out.println("Es multiplo de 5: true");

        }else{
            System.out.println("Es multiplo de 5: false");
        }

        //Poner ifs(bucles) para saber si es multiplo de 15
        if(numero % 15 == 0){

            System.out.println("Es multiplo de 15: true");

        }else{
            System.out.println("Es multiplo de 15: false");
        }

        //Poner ifs(bucles) para saber si es multiplo de 5
        if(numero % 5 == 0){

            System.out.println("Es multiplo de 5: true");

        }else{
            System.out.println("Es multiplo de 5: false");
        }

        // Última cifra: resto de dividir entre 10
        System.out.println("Ultima cifra: " + numero % 10);

        // Número sin la última cifra: división entera entre 10
        System.out.println("Sin la ultima cifra: " + numero / 10);

        sc.close();

    }



        // TODO: lee el numero, calcula los cuatro booleanos, la ultima cifra y el numero sin la ultima cifra
    }

