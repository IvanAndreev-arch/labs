import java.util.*;

/**
 * Программа для учёта продаж в магазине.
 * Демонстрирует использование HashSet для уникальных товаров
 * и HashMap для подсчёта количества продаж.
 */
public class SalesTracker {

    // HashSet хранит уникальные названия проданных товаров
    private Set<String> soldItems = new HashSet<>();

    // HashMap хранит общее количество продаж каждого товара
    private Map<String, Integer> quantityMap = new HashMap<>();

    /**
     * Добавляет продажу товара
     * @param item название товара
     * @param quantity количество проданных единиц
     */
    public void addSale(String item, int quantity) {
        soldItems.add(item);  // Добавляем в множество (дубликаты игнорируются)
        quantityMap.merge(item, quantity, Integer::sum);  // Увеличиваем счётчик
    }

    /**
     * Выводит все уникальные товары, которые были проданы
     */
    public void showSoldItems() {
        System.out.println("Проданные товары: " + soldItems);
    }

    /**
     * Возвращает общее количество проданных единиц
     */
    public int getTotalSales() {
        return quantityMap.values().stream().mapToInt(Integer::intValue).sum();
    }

    /**
     * Возвращает название самого популярного товара
     */
    public String getMostPopular() {
        return quantityMap.entrySet().stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .orElse("Нет продаж");
    }

    /**
     * Пример использования класса SalesTracker
     */
    public static void main(String[] args) {
        SalesTracker tracker = new SalesTracker();

        // Добавляем продажи
        tracker.addSale("Хлеб", 2);
        tracker.addSale("Молоко", 3);
        tracker.addSale("Хлеб", 1);   // Хлеб продаётся ещё раз
        tracker.addSale("Сыр", 2);

        // Выводим результаты
        tracker.showSoldItems();       // Все уникальные товары
        System.out.println("Общая сумма продаж: " + tracker.getTotalSales());  // Всего единиц
        System.out.println("Самый популярный товар: " + tracker.getMostPopular());  // Хлеб
    }
}