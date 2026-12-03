package test;

import dataStructures.Iterator;
import dataStructures.Map.Entry;
import dataStructures.Set;
import dataStructures.SetLinkedList;
import dataStructures.exceptions.NoSuchElementException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Set interface and SetLinkedList implementation.
 */
public class SetLinkedListTest {

    private Set<String> set;

    /**
     * Initializes a new empty set before each test execution.
     */
    @BeforeEach
    public void setup() {
        // [Arrange] Cria um conjunto novo e vazio antes de cada teste
        set = new SetLinkedList<>();
    }

    /**
     * Tests the initial state of an empty set.
     */
    @Test
    public void testEmptySet() {
        // [Act] & [Assert] Verifica estado inicial em conjunto vazio
        assertTrue(set.isEmpty());
        assertEquals(0, set.size());
        assertFalse(set.contains("A"));
        assertFalse(set.contains(null));
        assertNull(set.get("A"));
        assertNull(set.get(null));
        assertNull(set.remove("A"));
        assertFalse(set.iterator().hasNext());
    }

    /**
     * Tests inserting distinct elements, querying membership, and rejecting duplicates or null.
     */
    @Test
    public void testPutContainsAndDuplicates() {
        // [Act] Inserir elementos distintos deve devolver true
        assertTrue(set.put("Lisboa"));
        assertTrue(set.put("Porto"));
        assertTrue(set.put("Coimbra"));

        // [Assert] Verificar insercoes e consultas
        assertFalse(set.isEmpty());
        assertEquals(3, set.size());
        assertTrue(set.contains("Porto"));
        assertEquals("Porto", set.get("Porto"));

        // [Act] & [Assert] Inserir duplicado ou null deve devolver false e manter o tamanho
        assertFalse(set.put("Porto"));
        assertFalse(set.put(null));
        assertEquals(3, set.size());
    }

    /**
     * Tests replacing an existing entry with another equal entry and verifying the updated value.
     */
    @Test
    public void testReplace() {
        // [Arrange] Usar Entry para confirmar que o objeto interno e substituido pela mesma chave
        Set<Entry<Integer, String>> entrySet = new SetLinkedList<>();
        Entry<Integer, String> e1 = new Entry<>(1, "Antigo");
        Entry<Integer, String> e2 = new Entry<>(1, "Novo");

        // [Act] & [Assert]
        assertTrue(entrySet.put(e1));
        assertNull(entrySet.replace(new Entry<>(99, "Inexistente")));
        assertNull(entrySet.replace(null));

        Entry<Integer, String> old = entrySet.replace(e2);
        assertEquals("Antigo", old.value());
        assertEquals("Novo", entrySet.get(new Entry<>(1, null)).value());
        assertEquals(1, entrySet.size());
    }

    /**
     * Tests removing elements from the middle, head, tail, and single remaining position until empty.
     */
    @Test
    public void testRemoveHeadMiddleAndTail() {
        // [Arrange]
        set.put("A");
        set.put("B");
        set.put("C");
        set.put("D");

        // [Act] & [Assert] Remover inexistente ou null
        assertNull(set.remove("Z"));
        assertNull(set.remove(null));
        assertEquals(4, set.size());

        // Remover do meio ("B")
        assertEquals("B", set.remove("B"));
        assertFalse(set.contains("B"));
        assertEquals(3, set.size());

        // Remover o primeiro / cabeca ("A")
        assertEquals("A", set.remove("A"));
        assertFalse(set.contains("A"));
        assertEquals(2, set.size());

        // Remover o ultimo / cauda ("D")
        assertEquals("D", set.remove("D"));
        assertFalse(set.contains("D"));
        assertEquals(1, set.size());

        // Remover o unico elemento restante ("C")
        assertEquals("C", set.remove("C"));
        assertTrue(set.isEmpty());
        assertEquals(0, set.size());
    }

    /**
     * Tests iterating over all elements in the set, exhaustion exception, and rewinding.
     */
    @Test
    public void testIterator() {
        // [Arrange]
        String[] elements = {"Alfa", "Beta", "Gama", "Delta"};
        for (String el : elements) {
            set.put(el);
        }

        // Percorre todos os elementos com o iterador
        Iterator<String> it = set.iterator();
        Set<String> visited = new SetLinkedList<>();
        int count = 0;

        while (it.hasNext()) {
            String current = it.next();
            assertTrue(set.contains(current));
            assertTrue(visited.put(current));
            count++;
        }

        //Todos os elementos foram visitados exatamente uma vez
        assertEquals(elements.length, count);
        assertEquals(elements.length, visited.size());
        assertThrows(NoSuchElementException.class, it::next);

        // Reiniciar o iterador com rewind() deve permitir percorrer novamente todos os elementos
        it.rewind();
        int rewindCount = 0;
        while (it.hasNext()) {
            it.next();
            rewindCount++;
        }
        assertEquals(elements.length, rewindCount);
    }
}