import java.io.*;

/**
 * Программа для копирования содержимого одного файла в другой.
 * Демонстрирует обработку исключений при работе с файлами.
 */
public class FileCopier {
    public static void main(String[] args) {
        String source = "source.txt";  // Исходный файл
        String dest = "dest.txt";      // Целевой файл

        // Создаём тестовый файл source.txt с содержимым
        try (BufferedWriter w = new BufferedWriter(new FileWriter(source))) {
            w.write("Тестовое содержимое");
        } catch (IOException e) {
            System.out.println("Ошибка при создании тестового файла: " + e.getMessage());
        }

        BufferedReader reader = null;  // Читатель исходного файла
        BufferedWriter writer = null;  // Писатель целевого файла

        try {
            // Открываем файлы
            reader = new BufferedReader(new FileReader(source));
            writer = new BufferedWriter(new FileWriter(dest));

            // Построчное копирование
            String line;
            while ((line = reader.readLine()) != null) {
                writer.write(line);
                writer.newLine();  // Добавляем перенос строки
            }

            System.out.println("Копирование успешно завершено");

        } catch (FileNotFoundException e) {
            // Файл не найден
            System.out.println("Ошибка: файл не найден - " + e.getMessage());

        } catch (IOException e) {
            // Другая ошибка ввода-вывода
            System.out.println("Ошибка ввода/вывода: " + e.getMessage());

        } finally {
            // Блок finally выполняется всегда (даже при исключении)

            // Закрытие читающего файла
            if (reader != null) {
                try {
                    reader.close();
                    System.out.println("Исходный файл закрыт");
                } catch (IOException e) {
                    System.out.println("Ошибка при закрытии исходного файла: " + e.getMessage());
                }
            } else {
                System.out.println("Исходный файл не был открыт");
            }

            // Закрытие пишущего файла
            if (writer != null) {
                try {
                    writer.close();
                    System.out.println("Целевой файл закрыт");
                } catch (IOException e) {
                    System.out.println("Ошибка при закрытии целевого файла: " + e.getMessage());
                }
            } else {
                System.out.println("Целевой файл не был открыт");
            }
        }
    }
}