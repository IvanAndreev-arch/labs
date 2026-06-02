import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

/**
 * Главный класс для демонстрации работы хэш-таблицы и интернет-магазина.
 */
public class Main {
    public static void main(String[] args) {
        // ЗАДАНИЕ 1: собственная реализация HashTable
        System.out.println("ЗАДАНИЕ 1: HashTable с Generics\n");

        HashTable<String, Integer> table = new HashTable<>();

        // Добавление элементов (put)
        System.out.println("1. put(\"apple\", 5)");
        System.out.println("    put(\"banana\", 3)");
        System.out.println("    put(\"orange\", 7)");
        System.out.println("    put(\"pear\", 2)");
        table.put("apple", 5);
        table.put("banana", 3);
        table.put("orange", 7);
        table.put("pear", 2);

        // Размер таблицы
        System.out.println("\n2. size() = " + table.size());

        // Проверка на пустоту
        System.out.println("3. isEmpty() = " + table.isEmpty());

        // Получение значений по ключам
        System.out.println("\n4. get(\"banana\") = " + table.get("banana"));
        System.out.println(" get(\"orange\") = " + table.get("orange"));
        System.out.println(" get(\"grape\") = " + table.get("grape"));

        // Замена значения (put с существующим ключом)
        System.out.println("\n5. put(\"apple\", 10) - замена значения");
        table.put("apple", 10);
        System.out.println(" get(\"apple\") = " + table.get("apple"));

        // Удаление элемента
        System.out.println("\n6. remove(\"pear\") = " + table.remove("pear"));
        System.out.println(" size() после удаления = " + table.size());
        System.out.println(" get(\"pear\") = " + table.get("pear"));

        // Удаление всех оставшихся элементов
        table.remove("apple");
        table.remove("banana");
        table.remove("orange");
        System.out.println("\n7. После удаления всех: isEmpty() = " + table.isEmpty());

        // ЗАДАНИЕ 2: интернет-магазин на HashMap
        System.out.println("\n\nЗАДАНИЕ 2: Интернет-магазин (HashMap)\n");

        OnlineStore store = new OnlineStore();

        // Создание товаров для заказов
        List<OrderItem> items1 = Arrays.asList(
                new OrderItem("P001", "Ноутбук", 1, 50000),
                new OrderItem("P002", "Мышь", 2, 1500)
        );

        List<OrderItem> items2 = Arrays.asList(
                new OrderItem("P003", "Клавиатура", 1, 3000),
                new OrderItem("P004", "Монитор", 1, 25000)
        );

        List<OrderItem> items3 = Arrays.asList(
                new OrderItem("P001", "Ноутбук", 2, 50000),
                new OrderItem("P005", "Наушники", 1, 5000)
        );

        // Создание заказов
        Order order1 = new Order("ORD-001", LocalDate.of(2026, 4, 10), items1);
        Order order2 = new Order("ORD-002", LocalDate.of(2026, 4, 11), items2);
        Order order3 = new Order("ORD-003", LocalDate.of(2026, 4, 12), items3);

        // 1. Вставка заказов
        System.out.println("1. ВСТАВКА ЗАКАЗОВ");
        store.addOrder(order1);
        store.addOrder(order2);
        store.addOrder(order3);

        // 2. Поиск заказа
        System.out.println("\n2. ПОИСК ЗАКАЗА");
        Order found = store.getOrder("ORD-002");
        if (found != null) {
            System.out.println(" Сумма заказа: " + found.getTotalAmount() + " руб.");
        }
        store.getOrder("ORD-999");

        // 3. Изменение статуса
        System.out.println("\n3. ИЗМЕНЕНИЕ СТАТУСА");
        store.updateOrderStatus("ORD-001", "В ОБРАБОТКЕ");
        store.updateOrderStatus("ORD-001", "ОТПРАВЛЕН");
        store.updateOrderStatus("ORD-002", "ОТМЕНЕН");
        store.updateOrderStatus("ORD-999", "ДОСТАВЛЕН");

        // 4. Вывод всех заказов
        System.out.println("\n4. ВСЕ ЗАКАЗЫ");
        store.displayAllOrders();

        // 5. Удаление заказа
        System.out.println("\n5. УДАЛЕНИЕ ЗАКАЗА");
        store.removeOrder("ORD-002");
        store.removeOrder("ORD-999");

        // 6. Проверка после удаления
        System.out.println("\n6. ПОСЛЕ УДАЛЕНИЯ");
        store.displayAllOrders();
        System.out.println("\nКоличество заказов: " + store.size());
        System.out.println("Пусто? " + store.isEmpty());

        // 7. Изменение статуса удалённого заказа
        System.out.println("\n7. ИЗМЕНЕНИЕ СТАТУСА УДАЛЕННОГО ЗАКАЗА");
        store.updateOrderStatus("ORD-002", "ДОСТАВЛЕН");
    }
}