/**
 * Пользовательское исключение для случая, когда файл не найден.
 * Наследуется от Exception (проверяемое исключение).
 */
public class CustomFileNotFoundException extends Exception {

    // Конструктор принимает путь к файлу и формирует сообщение
    public CustomFileNotFoundException(String path) {
        super("Файл не найден: " + path);
    }
}