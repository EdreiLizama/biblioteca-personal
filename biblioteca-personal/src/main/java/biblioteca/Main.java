package biblioteca;

import java.util.Scanner;

/** Etapa 1: programacion estructurada. Solo el menu; la logica va en Biblioteca. */
public class Main {

    private static final int MAX_LIBROS = 100;

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        // Arreglos paralelos: la posicion i describe al mismo libro en los tres.
        String[] titulos = new String[MAX_LIBROS];
        String[] autores = new String[MAX_LIBROS];
        boolean[] disponibles = new boolean[MAX_LIBROS];
        int total = 0;

        String opcion;
        do {
            System.out.println("\n=== Biblioteca personal ===");
            System.out.println("1. Agregar libro");
            System.out.println("2. Listar libros");
            System.out.println("3. Buscar por titulo");
            System.out.println("4. Prestar libro");
            System.out.println("5. Devolver libro");
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            opcion = entrada.nextLine().trim();

            switch (opcion) {
                case "1" -> {
                    // EJEMPLO RESUELTO: usalo como guia para las demas opciones.
                    System.out.print("Titulo: ");
                    String titulo = entrada.nextLine().trim();
                    System.out.print("Autor: ");
                    String autor = entrada.nextLine().trim();
                    int nuevoTotal = Biblioteca.agregarLibro(
                            titulos, autores, disponibles, total, titulo, autor);
                    System.out.println(nuevoTotal > total
                            ? "Libro agregado."
                            : "No se pudo agregar.");
                    total = nuevoTotal;
                }
                case "2" -> System.out.println(Biblioteca.listar(titulos, autores, disponibles, total));
                case "3" -> System.out.println("TODO: buscar");
                case "4" -> System.out.println("TODO: prestar");
                case "5" -> System.out.println("TODO: devolver");
                case "0" -> System.out.println("Hasta luego.");
                default -> System.out.println("Opcion no valida.");
            }
        } while (!opcion.equals("0"));

       entrada.close();
        
    }
}
