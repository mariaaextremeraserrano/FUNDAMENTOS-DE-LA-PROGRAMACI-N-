package TEMA3EJS;
/*
 * EJERCICIO 17: Simulador de cajero automático
 *
 * El programa parte de un saldo inicial de 500 euros. Muestra un menú en bucle
 * hasta que el usuario elija la opción 4 (Salir):
 *   1. Consultar saldo
 *   2. Ingresar dinero (solo permite cantidades > 0; si no, "Cantidad inválida")
 *   3. Retirar dinero (solo permite cantidades > 0 y <= saldo; si no, "Operación no permitida")
 *   4. Salir
 * Si introduce otra opción, muestra "Opción incorrecta".
 *
 * Ejemplo. Entradas: 1, 2, 150, 3, 700, 3, 200, 4
 * Salida esperada (resumida):
 *     Saldo actual: 500 €
 *     Saldo actual: 650 €
 *     Operación no permitida
 *     Saldo actual: 450 €
 *     Hasta pronto
 *
 * Cómo se evalúa (sobre 10):
 *      2  Compila y repite el menú hasta pulsar 4
 *      2  Usa switch (o if-else if) limpio para las opciones
 *      3  Valida ingresos positivos y retiros sin dejar saldo negativo
 *      2  Gestiona opciones fuera de 1..4
 *      1  Muestra despedida al salir
 *
 * Criterios de evaluación de RA3 que trabaja: a, b, e, g
 */
import java.util.Scanner;

public class Ejercicio17 {
    public static void main(String[] args) {
        System.out.println("Ejercicio 18");
        Scanner sc = new Scanner(System.in);

        int saldo = 500;
        int opcion;

        do {
            System.out.println("1. Consultar saldo");
            System.out.println("2. Ingresar dinero");
            System.out.println("3. Retirar dinero");
            System.out.println("4. Salir");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("Saldo actual: " + saldo + " €");
                    break;
                case 2:
                    System.out.println("Cantidad a ingresar:");
                    int ingreso = sc.nextInt();
                    if (ingreso > 0) {
                        saldo += ingreso;
                        System.out.println("Saldo actual: " + saldo + " €");
                    } else {
                        System.out.println("Cantidad inválida");
                    }
                    break;
                case 3:
                    System.out.println("Cantidad a retirar:");
                    int retiro = sc.nextInt();
                    if (retiro > 0 && retiro <= saldo) {
                        saldo -= retiro;
                        System.out.println("Saldo actual: " + saldo + " €");
                    } else {
                        System.out.println("Operación no permitida");
                    }
                    break;
                case 4:
                    System.out.println("Hasta pronto");
                    break;
                default:
                    System.out.println("Opción incorrecta");
            }
        } while (opcion != 4);

        sc.close();
    }
}