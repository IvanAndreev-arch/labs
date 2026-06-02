import java.util.EmptyStackException;

/**
 * Обобщённый класс Stack, реализующий стек на основе массива.
 * Демонстрирует использование дженериков (generic types).
 *
 * @param <T> тип элементов, хранящихся в стеке
 */
public class Stack<T> {
    private T[] data;   // Массив для хранения элементов
    private int size;   // Текущее количество элементов в стеке

    /**
     * Конструктор: создаёт стек с заданной вместимостью
     * @param capacity максимальное количество элементов
     */
    @SuppressWarnings("unchecked")
    public Stack(int capacity) {
        data = (T[]) new Object[capacity];  // Нельзя создать generic-массив напрямую
        size = 0;
    }

    /**
     * Добавляет элемент на вершину стека
     * @param element добавляемый элемент
     * @throws IllegalArgumentException если стек заполнен
     */
    public void push(T element) {
        if (size == data.length) {
            throw new IllegalArgumentException("Stack full");
        }
        data[size] = element;  // Ошибка в оригинале: было data[data.length]
        size++;
    }

    /**
     * Удаляет и возвращает элемент с вершины стека
     * @return элемент с вершины стека
     * @throws EmptyStackException если стек пуст
     */
    public T pop() {
        if (size == 0) {
            throw new EmptyStackException();
        }
        size--;
        T element = data[size];
        data[size] = null;  // Помогаем сборщику мусора
        return element;
    }

    /**
     * Возвращает элемент с вершины стека без удаления
     * @return элемент с вершины стека
     * @throws EmptyStackException если стек пуст
     */
    public T peek() {
        if (size == 0) {
            throw new EmptyStackException();
        }
        return data[size - 1];
    }

    /**
     * Пример использования класса Stack
     */
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>(10);  // Стек для Integer

        stack.push(1);
        stack.push(2);
        stack.push(3);

        System.out.println(stack.pop());   // 3 (удаляется с вершины)
        System.out.println(stack.peek());  // 2 (остаётся на вершине)

        stack.push(4);
        System.out.println(stack.pop());   // 4
    }
}