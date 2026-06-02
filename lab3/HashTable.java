import java.util.LinkedList;

/**
 * Реализация хэш-таблицы с методом цепочек для разрешения коллизий.
 * Использует generic типы K (ключ) и V (значение).
 */
public class HashTable<K, V> {

    // Внутренний класс для хранения пары ключ-значение
    private static class Entry<K, V> {
        K key;
        V value;
        Entry(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    // Массив корзин (buckets), каждая корзина — связный список
    private LinkedList<Entry<K, V>>[] buckets;
    private int size;  // Количество элементов в таблице

    // Конструктор: создаём массив из 16 корзин (начальная вместимость)
    @SuppressWarnings("unchecked")
    public HashTable() {
        buckets = (LinkedList<Entry<K, V>>[]) new LinkedList[16];
        size = 0;
    }

    // Хэш-функция: вычисляет индекс корзины по ключу
    private int hash(K key) {
        return key == null ? 0 : Math.abs(key.hashCode()) % buckets.length;
    }

    /**
     * Добавляет пару ключ-значение в таблицу.
     * Если ключ уже существует, значение заменяется.
     */
    public void put(K key, V value) {
        int index = hash(key);
        if (buckets[index] == null) {
            buckets[index] = new LinkedList<>();
        }
        // Проверяем, нет ли уже такого ключа
        for (Entry<K, V> entry : buckets[index]) {
            if (entry.key.equals(key)) {
                entry.value = value;  // Замена значения
                return;
            }
        }
        // Ключа не было — добавляем новую пару
        buckets[index].add(new Entry<>(key, value));
        size++;
    }

    /**
     * Возвращает значение по ключу.
     * Если ключ не найден — возвращает null.
     */
    public V get(K key) {
        int index = hash(key);
        if (buckets[index] == null) {
            return null;
        }
        for (Entry<K, V> entry : buckets[index]) {
            if (entry.key.equals(key)) {
                return entry.value;
            }
        }
        return null;
    }

    /**
     * Удаляет пару по ключу и возвращает удалённое значение.
     * Если ключ не найден — возвращает null.
     */
    public V remove(K key) {
        int index = hash(key);
        if (buckets[index] == null) {
            return null;
        }
        for (Entry<K, V> entry : buckets[index]) {
            if (entry.key.equals(key)) {
                V value = entry.value;
                buckets[index].remove(entry);
                size--;
                return value;
            }
        }
        return null;
    }

    // Возвращает количество элементов в таблице
    public int size() {
        return size;
    }

    // Проверяет, пуста ли таблица
    public boolean isEmpty() {
        return size == 0;
    }
}