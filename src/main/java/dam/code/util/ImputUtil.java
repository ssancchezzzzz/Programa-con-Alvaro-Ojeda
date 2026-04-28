package dam.code.util;

import java.util.Scanner;

public class ImputUtil {
    private static Scanner sc = new Scanner(System.in);

    public static String leerTexto(String mensaje) {
        System.out.println(mensaje);
        return sc.nextLine();
    }

    public static double leerNota(String mensaje) {
        double nota;

        do {
            System.out.println(mensaje);
            nota = sc.nextDouble();
            sc.nextLine();

            if (nota < 0 || nota > 10) {
                System.out.println("Nota Incorrecta");
            }

        } while (nota < 0 || nota > 10);

        return nota;
    }
}
