/**
 * Класс, представляющий позицию в заказе (один товар с количеством).
 */
public class OrderItem {
    private String productId;     // Уникальный идентификатор товара
    private String productName;   // Название товара
    private int quantity;         // Количество единиц
    private double price;         // Цена за одну единицу

    // Конструктор
    public OrderItem(String productId, String productName, int quantity, double price) {
        this.productId = productId;
        this.productName = productName;
        this.quantity = quantity;
        this.price = price;
    }

    // Геттеры
    public String getProductId() { return productId; }
    public String getProductName() { return productName; }
    public int getQuantity() { return quantity; }
    public double getPrice() { return price; }

    // Общая стоимость данной позиции (количество умножить на цену)
    public double getTotal() {
        return quantity * price;
    }

    // Переопределённый toString для красивого вывода
    @Override
    public String toString() {
        return String.format("%s (x%d) - %.2f руб.", productName, quantity, getTotal());
    }
}