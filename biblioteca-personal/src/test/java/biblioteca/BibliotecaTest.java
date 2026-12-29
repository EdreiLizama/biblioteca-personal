package biblioteca;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

class BibliotecaTest {

    private final String[] titulos = new String[2];
    private final String[] autores = new String[2];
    private final boolean[] disponibles = new boolean[2];

    @Test
    void agregaUnLibro() {
        int total = Biblioteca.agregarLibro(titulos, autores, disponibles, 0, "Rayuela", "Cortazar");
        assertEquals(1, total);
        assertTrue(disponibles[0]);
    }

    @Disabled("Quita esta linea cuando programes buscarPorTitulo")
    @Test
    void buscaSinImportarMayusculas() {
        titulos[0] = "Rayuela";
        assertEquals(0, Biblioteca.buscarPorTitulo(titulos, 1, "rayuela"));
        assertEquals(-1, Biblioteca.buscarPorTitulo(titulos, 1, "Otro"));
    }

    @Disabled("Quita esta linea cuando programes prestar")
    @Test
    void noPrestaDosVeces() {
        disponibles[0] = true;
        assertTrue(Biblioteca.prestar(disponibles, 1, 0));
        assertFalse(Biblioteca.prestar(disponibles, 1, 0));
    }

    @Disabled("Quita esta linea cuando programes devolver")
    @Test
    void devuelveUnLibroPrestado() {
        assertTrue(Biblioteca.devolver(disponibles, 1, 0));
        assertFalse(Biblioteca.devolver(disponibles, 1, 0));
    }

    // TODO: agrega pruebas para biblioteca llena y posiciones negativas.
}
