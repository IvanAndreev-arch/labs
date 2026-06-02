import java.io.*;

/**
 * Программа для чтения файла с использованием пользовательского исключения.
 * Демонстрирует создание и выбрасывание собственного исключения.
 */
public class FileReaderProgram {
    public static void main(String[] args) {
        String fileName = "test.txt";  // Имя файла для чтения

        System.out.println("Попытка прочитать файл: " + fileName);

        // try-with-resources — автоматическое закрытие ресурсов
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
            System.out.println("Файл успешно прочитан!");

        } catch (FileNotFoundException e) {
            // Файл не найден — создаём и выбрасываем своё исключение
            CustomFileNotFoundException ex = new CustomFileNotFoundException(fileName);
            System.out.println("Ошибка: " + ex.getMessage());
            // Логируем исключение
            ExceptionLogger.log(ex);

        } catch (IOException e) {
            // Другая ошибка ввода-вывода
            System.out.println("Ошибка ввода/вывода: " + e.getMessage());
            // Логируем исключение
            ExceptionLogger.log(e);
        }
    }
}