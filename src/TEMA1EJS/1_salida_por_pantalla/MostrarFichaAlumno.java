/*
 * EJERCICIO 3: Ficha de un alumno con formato (con Scanner)
 * Pide al usuario, con Scanner, los siguientes datos:
 *   - Nombre (texto completo, p. ej. "Ana García")
 *   - Edad (entero)
 *   - Nota media (decimal, p. ej. 7.456)
 *
 * Después muestra por pantalla, usando printf, esta línea:
 *   Alumno: <nombre> | Edad: <edad> | Media: <media con 2 decimales>
 *
 * Pistas:
 *   - sc.nextLine() lee una línea completa de texto.
 *   - sc.nextDouble() lee un decimal; usa punto o coma según tu configuración.
 *   - Para texto usa %s, para enteros %d, para decimales con 2 cifras %.2f.
 */
import java.util.Scanner;

public class MostrarFichaAlumno {
    public static void main() {

        Scanner sc = new Scanner(System.in);

        System.out.println("Nombre:");
        String Nombre;
        Nombre = sc.nextLine();

        System.out.println("Edad: ");
        int Edad;
        Edad = sc.nextInt();

        System.out.println("Nota media: ");
        double NotaMedia;
        NotaMedia = sc.nextDouble();

        System.out.printf("----FICHA ALUMNO----");
        System.out.printf("Alumno: %s" + Nombre);
        System.out.println("Edad: %d" + Edad);
        System.out.printf("Nota Media: %.2f." + NotaMedia);



        // TODO: pide el nombre completo con print y nextLine

        // TODO: pide la edad con nextInt

        // TODO: pide la nota media con nextDouble

        // TODO: muestra la ficha con System.out.printf
        System.out.println("Fin de la ficha");

        sc.close();
    }
}
