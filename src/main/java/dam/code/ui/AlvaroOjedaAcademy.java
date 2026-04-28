package dam.code.ui;

import java.util.Scanner;

public class AlvaroOjedaAcademy {

    private static final Scanner sc = new Scanner(System.in);

    public static int MenuOjedaAcademy() {
        System.out.println("\n---MENÚ ÁLVARO OJEDA---");
        System.out.println("1. Mostrar alumno");
        System.out.println("2. Aprobados/Suspensos");
        System.out.println("3. Buscar alumno");
        System.out.println("4. Modificar la nota");
        System.out.println("5. Estadisticas");
        System.out.println("6. Sobre la media");
        System.out.println("7. Mostrar aprobados");
        System.out.println("8. Salir");
        System.out.print("Opcion: ");


        return sc.nextInt();
    }
}
