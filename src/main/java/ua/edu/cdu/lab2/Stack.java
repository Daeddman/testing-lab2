package ua.edu.cdu.lab2;

import java.util.Arrays;
import java.util.EmptyStackException;

/**
 * Власна реалізація стеку на основі масиву (варіант 2).
 * Масив автоматично збільшується вдвічі, коли місце закінчується.
 */
public class Stack<T> {

    private static final int DEFAULT_CAPACITY = 10;

    private Object[] elements;
    private int size;

    public Stack() {
        this(DEFAULT_CAPACITY);
    }

    public Stack(int initialCapacity) {
        if (initialCapacity <= 0) {
            throw new IllegalArgumentException("Місткість стеку має бути додатною: " + initialCapacity);
        }
        elements = new Object[initialCapacity];
    }

    /** Додає елемент на вершину стеку. */
    public void push(T item) {
        if (size == elements.length) {
            elements = Arrays.copyOf(elements, elements.length * 2);
        }
        elements[size++] = item;
    }

    /** Знімає та повертає елемент з вершини стеку. */
    @SuppressWarnings("unchecked")
    public T pop() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        T item = (T) elements[--size];
        elements[size] = null; // щоб не тримати посилання на знятий об'єкт
        return item;
    }

    /** Повертає елемент з вершини стеку, не знімаючи його. */
    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return (T) elements[size - 1];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }
}
