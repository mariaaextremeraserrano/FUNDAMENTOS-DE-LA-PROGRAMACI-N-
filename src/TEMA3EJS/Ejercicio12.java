package TEMA3EJS;/*
 * EJERCICIO 3: Suma de pares entre dos números
 *
 * Pide dos números enteros (inicio y fin). Calcula y muestra la suma de todos
 * los números pares comprendidos entre ambos (ambos incluidos). Si inicio es
 * mayor que fin, muestra "Rango inválido".
 *
 * Ejemplo. Entrada: 2 y 8
 * Salida esperada:
 *     Ejercicio 3
 *     Suma de pares: 20
 *
 * Más pruebas:
 *   Entrada: 3 y 3 -> Suma de pares: 0
 *   Entrada: 4 y 4 -> Suma de pares: 4
 *   Entrada: 10 y 5 -> Rango inválido
 *   Entrada: -4 y 2 -> Suma de pares: -4  (-4 + -2 + 0 + 2)
 *
 * Cómo se evalúa (sobre 10):
 *      2  Compila y lee ambos datos
 *      2  Detecta si inicio > fin
 *      4  Acumula correctamente solo los pares en el rango inclusive
 *      2  Funciona con números negativos y rangos de un solo número
 *
 * Criterios de evaluación de RA3 que trabaja: a, b, f
 */
import java.util.Scanner;

public class Ejercicio12 {
    public static void main(String[] args) {
        System.out.println("Ejercicio 3");
        Scanner sc = new Scanner(System.in);

        System.out.println("Introduce el inicio:");
        int inicio = sc.nextInt();
        System.out.println("Introduce el fin:");
        int fin = sc.nextInt();

        if(inicio > fin) {
            System.out.println("Rango invalido");
        }else{
            int suma = 0;
            for (int i = inicio; i <= fin; i++) {
                if (i % 2 == 0) {
                    suma += i;
                }
            }
            System.out.println("Suma de pares: " + suma);
        }
        sc.close();
    }


        // TODO: valida el rango, recorre desde inicio hasta fin y suma los pares


    }
