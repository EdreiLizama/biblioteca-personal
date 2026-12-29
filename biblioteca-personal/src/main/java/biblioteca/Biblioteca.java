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

    public static String listar (String[] titulos, String[] autores, boolean[] disponibles, int total){
        if (total==0){
            return "No hay libros";
            
        }

        String lista ="";

        // Paso 3: Recorrer solo hasta 'total' (no hasta titulos.length, porque puede haber espacios vacíos)
         for (int i = 0; i < total; i++) {
        // Convertimos el boolean (true/false) a un texto más amigable
        String estado = disponibles[i] ? "Disponible" : "Prestado";
        
        // Agregamos número (i + 1 para que empiece en 1), título, autor y estado
        // El "\n" sirve para hacer un salto de línea por cada libro
        lista += (i + 1) + ". " + titulos[i] + " - " + autores[i] + " (" + estado + ")\n";
        }

        return lista;
    }
}
