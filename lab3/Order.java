import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * Класс, представляющий заказ в интернет-магазине.
 * Содержит номер заказа, дату, список товаров и статус.
 */
public class Order {
    private String orderNumber;           // Уникальный номер заказа
    private LocalDate orderDate;          // Дата создания заказа
    private List<OrderItem> items;        // Список товаров в заказе
    private String status;                // Текущий статус заказа

    // Конструктор
    public Order(String orderNumber, LocalDate orderDate, List<OrderItem> items) {
        this.orderNumber = orderNumber;
        this.orderDate = orderDate;
        this.items = new ArrayList<>(items);
        this.status = "Новый";            // Статус по умолчанию
    }

    // Геттеры
    public String getOrderNumber() { return orderNumber; }
    public LocalDate getOrderDate() { return orderDate; }
    public List<OrderItem> getItems() { return new ArrayList<>(items); }
    public String getStatus() { return status; }

    // Сеттер для статуса (статус можно менять)
    public void setStatus(String status) {
        this.status = status;
    }

    // Вычисление общей суммы заказа (сумма всех позиций)
    public double getTotalAmount() {
        return items.stream().mapToDouble(OrderItem::getTotal).sum();
    }

    // Переопределённый toString для красивой печати заказа
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Заказ N").append(orderNumber);
        sb.append(" Дата: ").append(orderDate);
        sb.append(" Статус: ").append(status).append("\n");
        sb.append("Товары:\n");
        for (OrderItem item : items) {
            sb.append("  ").append(item).append("\n");
        }
        sb.append(String.format("Итого: %.2f руб.", getTotalAmount()));
        return sb.toString();
    }
}