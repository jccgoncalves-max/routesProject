package test;

import dataStructures.BSTree;
import dataStructures.Comparator;
import dataStructures.Iterator;
import dataStructures.Map.Entry;
import dataStructures.SortedMap;
import dataStructures.exceptions.EmptyMapException;
import dataStructures.exceptions.NoSuchElementException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the SortedMap interface and BSTree implementation.
 */
public class BSTreeTest {

    private SortedMap<Integer, String> map;

    /**
     * Initializes a new empty binary search tree before each test execution.
     */
    @BeforeEach
    public void setup() {
        // [Arrange] Cria uma arvore nova e vazia antes de cada teste
        map = new BSTree<>();
    }

    /**
     * Tests the initial state of an empty tree and empty-map exceptions.
     */
    @Test
    public void testEmptyTree() {
        // [Act] & [Assert] Verifica estado inicial e excecoes em arvore vazia
        assertTrue(map.isEmpty());
        assertEquals(0, map.size());
        assertNull(map.get(10));
        assertNull(map.remove(10));
        assertThrows(EmptyMapException.class, () -> map.minEntry());
        assertThrows(EmptyMapException.class, () -> map.maxEntry());
    }

    /**
     * Tests inserting new entries and updating values of existing keys.
     */
    @Test
    public void testPutAndGet() {
        // [Act] Inserir novos elementos
        assertNull(map.put(20, "Vinte"));
        assertNull(map.put(10, "Dez"));
        assertNull(map.put(30, "Trinta"));

        // [Assert] Verificar insercoes
        assertFalse(map.isEmpty());
        assertEquals(3, map.size());
        assertEquals("Dez", map.get(10));
        assertEquals("Vinte", map.get(20));
        assertEquals("Trinta", map.get(30));

        // [Act] & [Assert] Atualizar uma chave existente deve devolver o valor antigo e manter o tamanho
        assertEquals("Vinte", map.put(20, "Vinte Atualizado"));
        assertEquals("Vinte Atualizado", map.get(20));
        assertEquals(3, map.size());
    }

    /**
     * Tests retrieving the entries with minimum and maximum keys.
     */
    @Test
    public void testMinAndMaxEntry() {
        // [Arrange]
        map.put(50, "Cinquenta");
        map.put(20, "Vinte");
        map.put(80, "Oitenta");
        map.put(10, "Dez");
        map.put(90, "Noventa");

        // [Act] & [Assert]
        assertEquals(10, map.minEntry().key());
        assertEquals("Dez", map.minEntry().value());
        assertEquals(90, map.maxEntry().key());
        assertEquals("Noventa", map.maxEntry().value());
    }

    /**
     * Tests that the in-order iterator visits all entries in ascending key order.
     */
    @Test
    public void testIteratorOrder() {
        // [Arrange] Inserir chaves desordenadas para confirmar que o iterador In-Order as ordena
        int[] keys = {40, 15, 60, 10, 25, 50, 75};
        for (int k : keys) {
            map.put(k, "Val" + k);
        }

        // [Act] & [Assert] Percorrer com iterador verificando a cada passo se a ordenacao se mantem
        Iterator<Entry<Integer, String>> it = map.iterator();
        Integer previousKey = null;
        int count = 0;

        while (it.hasNext()) {
            Entry<Integer, String> current = it.next();
            if (previousKey != null) {
                assertTrue(previousKey < current.key(),
                        "A ordem falhou entre " + previousKey + " e " + current.key());
            }
            previousKey = current.key();
            count++;
        }

        assertEquals(keys.length, count);
        assertThrows(NoSuchElementException.class, it::next);
    }

    /**
     * Tests constructing a BSTree with a custom comparator (descending order).
     */
    @Test
    public void testCustomComparatorConstructor() {
        // [Arrange] Criar arvore com comparador de ordem decrescente
        Comparator<Integer> reverseOrder = (a, b) -> b.compareTo(a);
        SortedMap<Integer, String> customMap = new BSTree<>(reverseOrder);

        // [Act]
        customMap.put(10, "Dez");
        customMap.put(30, "Trinta");
        customMap.put(20, "Vinte");

        // [Assert] O minimo e maximo devem refletir o comparador personalizado
        assertEquals(30, customMap.minEntry().key());
        assertEquals(10, customMap.maxEntry().key());

        Iterator<Entry<Integer, String>> it = customMap.iterator();
        assertEquals(30, it.next().key());
        assertEquals(20, it.next().key());
        assertEquals(10, it.next().key());
        assertFalse(it.hasNext());
    }

    /**
     * Tests removing a non-existent key, a leaf node, and a node with a single child.
     */
    @Test
    public void testRemoveLeafAndSingleChild() {

        map.put(30, "Trinta");
        map.put(20, "Vinte");
        map.put(40, "Quarenta");
        map.put(10, "Dez");

        //Remover chave inexistente
        assertNull(map.remove(99));

        // Caso 1: remover folha
        assertEquals("Quarenta", map.remove(40));
        assertNull(map.get(40));
        assertEquals(3, map.size());

        // Caso 2: remover no com apenas 1 filho (20 tem filho 10)
        assertEquals("Vinte", map.remove(20));
        assertNull(map.get(20));
        assertEquals("Dez", map.get(10));
        assertEquals(2, map.size());
    }

    /**
     * Tests removing a node with two children and removing the root until the tree is empty.
     */
    @Test
    public void testRemoveTwoChildrenAndRoot() {
        // [Arrange]
        map.put(50, "Cinquenta");
        map.put(30, "Trinta");
        map.put(70, "Setenta");
        map.put(20, "Vinte");
        map.put(40, "Quarenta");

        // Caso 3: remover no com 2 filhos (30)
        assertEquals("Trinta", map.remove(30));
        assertNull(map.get(30));
        assertEquals("Vinte", map.get(20));
        assertEquals("Quarenta", map.get(40));
        assertEquals(4, map.size());

        // Caso 3 na raiz: remover a propria raiz (50)
        assertEquals("Cinquenta", map.remove(50));
        assertNull(map.get(50));
        assertEquals(3, map.size());
        assertEquals(20, map.minEntry().key());
        assertEquals(70, map.maxEntry().key());

        // Esvaziar completamente a arvore (incluindo raiz com 1 filho e raiz folha)
        assertEquals("Vinte", map.remove(20));
        assertEquals("Quarenta", map.remove(40));
        assertEquals("Setenta", map.remove(70));
        assertTrue(map.isEmpty());
        assertEquals(0, map.size());
    }
}