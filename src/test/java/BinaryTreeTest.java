package test.java;

import main.java.Association;
import main.java.BinaryTree;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BinaryTreeTest {

    @Test
    public void testInsertAndSearch() {
        BinaryTree<Association<String, String>> tree = new BinaryTree<>();
        Association<String, String> word1 = new Association<>("dog", "perro");
        Association<String, String> word2 = new Association<>("house", "casa");

        // Prueba de inserción
        tree.insert(word1);
        tree.insert(word2);

        // Prueba de búsqueda exitosa
        Association<String, String> searchResult = tree.search(new Association<>("dog", ""));
        assertNotNull(searchResult, "El elemento debería existir en el árbol");
        assertEquals("perro", searchResult.getValue(), "La traducción debe ser 'perro'");

        // Prueba de búsqueda fallida
        Association<String, String> notFoundResult = tree.search(new Association<>("cat", ""));
        assertNull(notFoundResult, "El elemento no debería existir en el árbol");
    }
}
