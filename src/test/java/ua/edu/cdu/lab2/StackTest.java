package ua.edu.cdu.lab2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.EmptyStackException;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

@DisplayName("Тести класу Stack<T>")
class StackTest {

    private Stack<String> stack;

    @BeforeEach
    void setUp() {
        // Arrange: перед кожним тестом — новий порожній стек
        stack = new Stack<>();
    }

    // ---------- позитивні сценарії ----------

    @Test
    @DisplayName("push кладе елемент на вершину, peek повертає останній доданий")
    void pushThenPeekReturnsLastElement() {
        stack.push("A");
        stack.push("B");

        assertEquals("B", stack.peek());
        assertEquals(2, stack.size());
    }

    @Test
    @DisplayName("pop повертає елементи у зворотному порядку (LIFO)")
    void popReturnsElementsInLifoOrder() {
        stack.push("A");
        stack.push("B");
        stack.push("C");

        assertEquals("C", stack.pop());
        assertEquals("B", stack.pop());
        assertEquals("A", stack.pop());
        assertTrue(stack.isEmpty());
    }

    @Test
    @DisplayName("peek не знімає елемент: перевірка стану через assertAll")
    void peekDoesNotRemoveElement() {
        stack.push("X");

        String top = stack.peek();

        assertAll("стан стеку після peek",
                () -> assertEquals("X", top),
                () -> assertEquals(1, stack.size()),
                () -> assertFalse(stack.isEmpty()));
    }

    // ---------- межові випадки ----------

    @Test
    @DisplayName("Межовий випадок: новий стек порожній")
    void newStackIsEmpty() {
        assertAll("порожній стек",
                () -> assertTrue(stack.isEmpty()),
                () -> assertEquals(0, stack.size()));
    }

    @Test
    @DisplayName("Межовий випадок: push і pop одного елемента повертають стек у порожній стан")
    void pushAndPopSingleElement() {
        stack.push("один");

        assertEquals("один", stack.pop());
        assertTrue(stack.isEmpty());
    }

    @Test
    @DisplayName("Межовий випадок: стек розширюється понад початкову місткість")
    void stackGrowsBeyondInitialCapacity() {
        Stack<Integer> small = new Stack<>(2);
        for (int i = 0; i < 1000; i++) {
            small.push(i);
        }

        assertEquals(1000, small.size());
        assertEquals(999, (int) small.peek());
    }

    // ---------- винятки ----------

    @Test
    @DisplayName("pop з порожнього стеку кидає EmptyStackException")
    void popFromEmptyStackThrows() {
        assertThrows(EmptyStackException.class, () -> stack.pop());
    }

    @Test
    @DisplayName("peek з порожнього стеку кидає EmptyStackException")
    void peekFromEmptyStackThrows() {
        assertThrows(EmptyStackException.class, () -> stack.peek());
    }

    @Test
    @DisplayName("pop після вилучення всіх елементів кидає EmptyStackException")
    void popAfterRemovingAllElementsThrows() {
        stack.push("A");
        stack.pop();

        assertThrows(EmptyStackException.class, () -> stack.pop());
    }

    @Test
    @DisplayName("Недодатна місткість у конструкторі кидає IllegalArgumentException")
    void nonPositiveCapacityThrows() {
        assertThrows(IllegalArgumentException.class, () -> new Stack<String>(0));
    }
}
