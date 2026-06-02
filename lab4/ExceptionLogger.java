import java.io.*;
import java.util.Date;

/**
 * Класс для логирования исключений в файл.
 * Записывает дату и сообщение об ошибке в файл exceptions.log.
 */
public class ExceptionLogger {

    // Статический метод для записи исключения в лог-файл
    public static void log(Exception e) {
        // try-with-resources: файл автоматически закроется после записи
        try (FileWriter fw = new FileWriter("exceptions.log", true)) {
            // Запись: текущая дата и время, затем сообщение об ошибке
            fw.write(new Date() + " | " + e.getMessage() + "\n");
        } catch (IOException ex) {
            // Если не удалось записать в лог — просто игнорируем
        }
    }
}