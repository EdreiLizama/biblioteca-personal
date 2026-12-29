package biblioteca;

/** Funciones de la biblioteca. Sin objetos todavia: eso llega en la etapa 2. */
public class Biblioteca {

    /** Ejemplo resuelto. Devuelve el nuevo total (igual al anterior si no se agrego). */
    public static int agregarLibro(String[] titulos, String[] autores, boolean[] disponibles,
                                   int total, String titulo, String autor) {
        if (total >= titulos.length || titulo.isBlank() || autor.isBlank()) {
            return total;
        }
        titulos[total] = titulo;
        autores[total] = autor;
        disponibles[total] = true;
        return total + 1;
    }

    /** Devuelve la posicion del libro, o -1 si no existe. */
    public static int buscarPorTitulo(String[] titulos, int total, String titulo) {
        // TODO: recorre solo hasta total. Consejo: investiga equalsIgnoreCase.
        return -1;
    }

    /** true si se presto; false si la posicion es invalida o ya estaba prestado. */
    public static boolean prestar(boolean[] disponibles, int total, int posicion) {
        // TODO: valida primero la posicion y despues la disponibilidad.
        return false;
    }

    /** true si se devolvio; false si la posicion es invalida o no estaba prestado. */
    public static boolean devolver(boolean[] disponibles, int total, int posicion) {
        // TODO: se parece a prestar. Anota la repeticion para refactorizar despues.
        return false;
    }

    // TODO: crea una funcion para listar. Consejo: que devuelva un String
    // en vez de imprimir, asi podras probarla.
}
