import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/*
Pruebas unitarias para BinaryTree: insertar y buscar.
*/
public class BinaryTreeTest {

    private BinaryTree<Asociacion<String, String>> arbol;

    @BeforeEach
    void setUp() {
        arbol = new BinaryTree<>();
        arbol.insertar(new Asociacion<>("maison", "casa"));
        arbol.insertar(new Asociacion<>("chien", "perro"));
        arbol.insertar(new Asociacion<>("oui", "si"));
    }

    //Tests de insertar

    @Test
    void insertar_encuentraElementoInsertado() {
        Asociacion<String, String> resultado = arbol.buscar(new Asociacion<>("maison", null));
        assertNotNull(resultado);
        assertEquals("casa", resultado.getValor());
    }

    //Insertar la misma clave de nuevo no debe romper nada
    @Test
    void insertar_noPermiteDuplicados() {
        arbol.insertar(new Asociacion<>("chien", "perro"));
        Asociacion<String, String> resultado = arbol.buscar(new Asociacion<>("chien", null));
        assertNotNull(resultado);
        assertEquals("perro", resultado.getValor());
    }

    //Tests de buscar

    @Test
    void buscar_elementoExistente() {
        Asociacion<String, String> resultado = arbol.buscar(new Asociacion<>("oui", null));
        assertNotNull(resultado);
        assertEquals("si", resultado.getValor());
    }

    @Test
    void buscar_elementoNoExistente_retornaNull() {
        Asociacion<String, String> resultado = arbol.buscar(new Asociacion<>("chat", null));
        assertNull(resultado);
    }

    @Test
    void buscar_arbolVacio_retornaNull() {
        BinaryTree<Asociacion<String, String>> vacio = new BinaryTree<>();
        Asociacion<String, String> resultado = vacio.buscar(new Asociacion<>("maison", null));
        assertNull(resultado);
    }
}
