package test;

import dataStructures.Queue;
import dataStructures.QueueInList;
import dataStructures.exceptions.EmptyQueueException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Queue interface and QueueInList implementation.
 */
public class QueueTest {

    private Queue<Integer> queue;

    /**
     * Initializes a new empty queue before each test execution.
     */
    @BeforeEach
    public void setup() {
        // [Arrange] Cria uma fila nova e vazia antes de cada teste
        queue = new QueueInList<>();
    }

    /**
     * Tests the initial state of a newly constructed queue and empty-queue exceptions.
     */
    @Test
    public void testNewQueueIsEmpty() {
        // [Act] & [Assert] Verifica estado inicial e excecoes em fila vazia
        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
        assertThrows(EmptyQueueException.class, () -> queue.dequeue());
        assertThrows(EmptyQueueException.class, () -> queue.peek());
    }

    /**
     * Tests the observable effects of enqueueing multiple elements and inspecting the front with peek.
     */
    @Test
    public void testEnqueueAndPeek() {
        // [Act] Insere varios elementos distintos (metodo void verificado pelos efeitos observaveis)
        queue.enqueue(10);
        assertFalse(queue.isEmpty());
        assertEquals(1, queue.size());
        assertEquals(10, queue.peek());

        queue.enqueue(20);
        assertEquals(2, queue.size());
        assertEquals(10, queue.peek());

        queue.enqueue(30);

        // [Assert] Confirma que peek consulta o primeiro sem o remover
        assertEquals(3, queue.size());
        assertEquals(10, queue.peek());
        assertEquals(10, queue.peek());
        assertEquals(3, queue.size());
    }

    /**
     * Tests FIFO (First-In, First-Out) removal order across multiple elements.
     */
    @Test
    public void testFIFOOrderDequeue() {
        // [Arrange] Coloca a fila num estado conhecido com tres elementos
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        // [Act] & [Assert] Remove pela ordem de chegada e verifica o estado a cada passo
        assertEquals(10, queue.dequeue());
        assertEquals(2, queue.size());
        assertEquals(20, queue.peek());

        assertEquals(20, queue.dequeue());
        assertEquals(1, queue.size());
        assertEquals(30, queue.peek());

        assertEquals(30, queue.dequeue());
        assertEquals(0, queue.size());
        assertTrue(queue.isEmpty());
        assertThrows(EmptyQueueException.class, () -> queue.dequeue());
    }

    /**
     * Tests inserting and removing a single element (boundary case).
     */
    @Test
    public void testSingleElement() {
        // [Act] Insere um unico elemento
        queue.enqueue(99);

        // [Assert] Verifica consulta e remocao do unico elemento
        assertFalse(queue.isEmpty());
        assertEquals(1, queue.size());
        assertEquals(99, queue.peek());
        assertEquals(99, queue.dequeue());
        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
    }

    /**
     * Tests emptying the queue completely and refilling it afterwards.
     */
    @Test
    public void testEmptyAndRefill() {
        // [Arrange] Enche e esvazia completamente a fila
        queue.enqueue(1);
        queue.enqueue(2);
        assertEquals(1, queue.dequeue());
        assertEquals(2, queue.dequeue());
        assertTrue(queue.isEmpty());

        // [Act] Volta a inserir novos elementos apos esvaziar
        queue.enqueue(100);
        queue.enqueue(200);

        // [Assert] Garante que a fila continua a respeitar o comportamento FIFO
        assertFalse(queue.isEmpty());
        assertEquals(2, queue.size());
        assertEquals(100, queue.peek());
        assertEquals(100, queue.dequeue());
        assertEquals(200, queue.dequeue());
        assertTrue(queue.isEmpty());
        assertEquals(0, queue.size());
    }
}