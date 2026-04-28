package dam.code.service;

import dam.code.ui.AlvaroOjedaAcademy;
import dam.code.util.ImputUtil;

import java.util.HashMap;

public class GestionNotasService {

    private final HashMap<String, Double> alumnos = new HashMap<>();

    public void AlvaroOjedaPoneTuNota() {
        cargarDatos();

        int opcion;

        do {
            opcion = AlvaroOjedaAcademy.MenuOjedaAcademy();

            switch (opcion) {
                case 1:
                    mostarAlumnos();
                    break;
                case 2:
                    mostrarAprobadosSuspensos();
                    break;
                case 3:
                    buscarAlumno();
                    break;
                case 4:
                    modificarNota();
                    break;
                case 5:
                    mostrarEstadisticas();
                    break;
                case 6:
                    alumnosSobreMedia();
                    break;
                case 7:
                    mostrarAprobados();
                    break;
                case 8:
                    System.out.println("Saliendo...");
                    break;
                default:
                    System.out.println("Opción invalida");
                    break;

            }
        } while (opcion != 8);
    }

    private void mostarAlumnos() {
        alumnos.forEach((n, nota) ->
                System.out.println("Alumno: " + n + " - Nota: " + nota));
    }

    private void mostrarAprobadosSuspensos() {
        long aprobados = alumnos.values().stream().filter(n -> n >= 5).count();
        long suspensos = alumnos.size() - aprobados;

        System.out.println("Suspensos: " + suspensos);
        System.out.println("Aprobados: " + aprobados);
    }

    private void buscarAlumno() {
        String nombre = ImputUtil.leerTexto("Buscar: ");

        if (alumnos.containsKey(nombre)) {
            System.out.println("Nota: " + alumnos.get(nombre));
        } else {
            System.out.println("Alumno: " + nombre + " no existe");
        }
    }

    private void modificarNota() {
        String nombre = ImputUtil.leerTexto("Alumno: ");

        if (alumnos.containsKey(nombre)) {
            double nota = ImputUtil.leerNota("Nueva nota (0-10): ");
            alumnos.put(nombre, nota);
        } else {
            System.out.println("Alumno: " + nombre + " no existe");
        }
    }

    private void mostrarEstadisticas() {
        double media = calcularMedia();
        double max = alumnos.values().stream().mapToDouble(Double::doubleValue).max().orElse(0);
        double min = alumnos.values().stream().mapToDouble(Double::doubleValue).min().orElse(0);

        System.out.println("Media: " + media);
        System.out.println("Max: " + max);
        System.out.println("Min: " + min);
    }

    private void alumnosSobreMedia() {
        double media = calcularMedia();
        long count = alumnos.values().stream().filter(n -> n > media).count();

        System.out.println("Media: " + media);
        System.out.println("Por encima de la media: " + count);
    }

    private void cargarDatos() {
        for (int i = 0; i < 5; i++) {
            String nombre = ImputUtil.leerTexto("Nombre: ");
            Double nota = ImputUtil.leerNota("Nota (0-10): ");
            alumnos.put(nombre, nota);
        }
    }

    private void mostrarAprobados() {
        alumnos.entrySet().stream().filter(e -> e.getValue() >= 5)
                .forEach(e -> System.out.println(e.getKey()));
    }

    private double calcularMedia() {
        return alumnos.values().stream().mapToDouble(Double::doubleValue).average().orElse(0);
    }
}
