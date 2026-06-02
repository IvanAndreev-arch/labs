import java.util.HashMap;

/**
 * Класс, управляющий заказами в интернет-магазине.
 * Использует встроенный HashMap для хранения заказов (ключ — номер заказа).
 */
public class OnlineStore {
    // Хранилище заказов: ключ — номер заказа, значение — объект Order
    private HashMap<String, Order> orders = new HashMap<>();

    // Добавление нового заказа
    public void addOrder(Order order) {
        orders.put(order.getOrderNumber(), order);
        System.out.println("Заказ " + order.getOrderNumber() + " добавлен");
    }

    // Поиск заказа по номеру
    public Order getOrder(String orderNumber) {
        Order order = orders.get(orderNumber);
        if (order == null) {
            System.out.println("Заказ " + orderNumber + " не найден");
        } else {
            System.out.println("Заказ " + orderNumber + " найден");
        }
        return order;
    }

    // Удаление заказа по номеру
    public Order removeOrder(String orderNumber) {
        Order removed = orders.remove(orderNumber);
        if (removed == null) {
            System.out.println("Заказ " + orderNumber + " не найден");
        } else {
            System.out.println("Заказ " + orderNumber + " удален");
        }
        return removed;
    }

    // Изменение статуса заказа
    public void updateOrderStatus(String orderNumber, String newStatus) {
        Order order = orders.get(orderNumber);
        if (order != null) {
            String oldStatus = order.getStatus();
            order.setStatus(newStatus);
            System.out.println("Статус заказа " + orderNumber + " изменен: " + oldStatus + " -> " + newStatus);
        } else {
            System.out.println("Заказ " + orderNumber + " не найден");
        }
    }

    // Вывод всех заказов (дополнительный метод для проверки)
    public void displayAllOrders() {
        if (orders.isEmpty()) {
            System.out.println("Нет заказов");
            return;
        }
        System.out.println("\nВСЕ ЗАКАЗЫ");
        for (Order order : orders.values()) {
            System.out.println(order);
        }
    }

    // Количество заказов
    public int size() {
        return orders.size();
    }

    // Проверка, есть ли заказы
    public boolean isEmpty() {
        return orders.isEmpty();
    }
}