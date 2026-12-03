package test;

import dataStructures.Iterator;
import dataStructures.Map;
import dataStructures.Map.Entry;
import dataStructures.SepChainHashTable;
import dataStructures.exceptions.NoSuchElementException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Map interface and SepChainHashTable implementation.
 */
public class SepChainHashTableTest {

    private Map<Integer, String> map;

    /**
     * Initializes a new empty hash table before each test execution.
     */
    @BeforeEach
    public void setup() {
        // [Arrange] Cria uma tabela de dispersao vazia antes de cada teste
        map = new SepChainHashTable<>();
    }

    /**
     * Tests the initial state of an empty hash table.
     */
    @Test
    public void testEmptyTable() {
        // [Act] & [Assert] Verifica estado inicial em tabela vazia
        assertTrue(map.isEmpty());
        assertEquals(0, map.size());
        assertNull(map.get(10));
        assertNull(map.remove(10));
        assertFalse(map.iterator().hasNext());
    }

    /**
     * Tests inserting new entries and updating values of existing keys.
     */
    @Test
    public void testPutAndGet() {
        // [Act] Inserir novas entradas deve devolver null
        assertNull(map.put(1, "Lisboa"));
        assertNull(map.put(2, "Coimbra"));
        assertNull(map.put(3, "Porto"));

        //Verificar insercoes
        assertFalse(map.isEmpty());
        assertEquals(3, map.size());
        assertEquals("Lisboa", map.get(1));
        assertEquals("Coimbra", map.get(2));
        assertEquals("Porto", map.get(3));

        //Atualizar uma chave existente deve devolver o valor antigo e manter o tamanho
        assertEquals("Coimbra", map.put(2, "Coimbra-B"));
        assertEquals("Coimbra-B", map.get(2));
        assertEquals(3, map.size());
    }

    /**
     * Tests handling collisions and automatic rehashing when load factor threshold is exceeded.
     */
    @Test
    public void testCollisionsAndRehash() {
        // Cria uma tabela com capacidade inicial reduzida (2)
        // para forcar colisoes e obrigar o rehash() a executar
        Map<Integer, String> smallMap = new SepChainHashTable<>(2);

        // Insere 20 elementos
        for (int i = 0; i < 20; i++) {
            assertNull(smallMap.put(i * 7, "Estacao_" + i));
        }

        //Confirma que nenhum elemento se perdeu apos o redimensionamento
        assertEquals(20, smallMap.size());
        for (int i = 0; i < 20; i++) {
            assertEquals("Estacao_" + i, smallMap.get(i * 7));
        }
    }

    /**
     * Tests removing entries from buckets with colliding keys until the table is empty.
     */
    @Test
    public void testRemoveWithCollisions() {
        //Capacidade pequena para garantir elementos no mesmo balde (colisao)
        Map<Integer, String> smallMap = new SepChainHashTable<>(3);
        smallMap.put(1, "Um");
        smallMap.put(6, "Seis");
        smallMap.put(11, "Onze");
        smallMap.put(16, "Dezasseis");

        // Remover chave que nao existe
        assertNull(smallMap.remove(99));
        assertEquals(4, smallMap.size());

        // Remover um elemento do meio das colisoes
        assertEquals("Seis", smallMap.remove(6));
        assertNull(smallMap.get(6));
        assertEquals(3, smallMap.size());

        // Garantir que os restantes elementos que colidiram continuam intactos
        assertEquals("Um", smallMap.get(1));
        assertEquals("Onze", smallMap.get(11));
        assertEquals("Dezasseis", smallMap.get(16));

        // Remover os restantes elementos ate esvaziar completamente a tabela
        assertEquals("Um", smallMap.remove(1));
        assertEquals("Dezasseis", smallMap.remove(16));
        assertEquals("Onze", smallMap.remove(11));
        assertTrue(smallMap.isEmpty());
        assertEquals(0, smallMap.size());
    }

    /**
     * Tests iterating over all entries in the hash table and rewinding the iterator.
     */
    @Test
    public void testIterator() {

        int[] keys = {10, 25, 33, 47, 52, 68};
        for (int k : keys) {
            map.put(k, "Val_" + k);
        }

        // Percorre todos os baldes usando o iterador
        Iterator<Entry<Integer, String>> it = map.iterator();
        int count = 0;

        while (it.hasNext()) {
            Entry<Integer, String> entry = it.next();
            assertEquals("Val_" + entry.key(), entry.value());
            count++;
        }

        // O iterador visitou exatamente todos os elementos inseridos
        assertEquals(keys.length, count);
        assertThrows(NoSuchElementException.class, it::next);

        // Reiniciar o iterador com rewind() deve permitir percorrer novamente todos os elementos
        it.rewind();
        int rewindCount = 0;
        while (it.hasNext()) {
            it.next();
            rewindCount++;
        }
        assertEquals(keys.length, rewindCount);
    }
}