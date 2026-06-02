/**
 * Главный класс для демонстрации работы с аннотациями и многопоточной обработкой данных.
 */
public class Main {
    public static void main(String[] args) {
        DataManager manager = new DataManager();

        // Регистрация всех процессоров обработки данных
        manager.registerDataProcessor(new FilterProcessor());     // Фильтрация по возрасту
        manager.registerDataProcessor(new TransformProcessor());  // Преобразование в верхний регистр
        manager.registerDataProcessor(new AggregateProcessor());  // Агрегация по первой букве

        // Выполнение полного цикла обработки
        manager.loadData("data.txt");    // Загрузка исходных данных
        manager.processData();            // Многопоточная обработка
        manager.saveData("output.txt");   // Сохранение результата
    }
}