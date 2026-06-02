import java.io.File;
import java.io.FileNotFoundException;
import java.util.*;

/**
 * Программа для подсчёта частоты слов в текстовом файле.
 * Выводит топ-10 самых часто встречающихся слов.
 */
public class TopWords {
    public static void main(String[] args) throws FileNotFoundException {
        String fileName = "text123.txt";  // Имя файла для анализа

        // HashMap для хранения слов и их количества
        Map<String, Integer> wordCount = new HashMap<>();

        // try-with-resources — автоматическое закрытие сканера
        try (Scanner scanner = new Scanner(new File(fileName))) {
            while (scanner.hasNext()) {
                // Читаем слово, приводим к нижнему регистру, удаляем всё кроме букв
                String word = scanner.next().toLowerCase().replaceAll("[^a-zA-Zа-яА-Я]", "");

                if (!word.isEmpty()) {
                    // Добавляем слово в карту или увеличиваем счётчик
                    wordCount.merge(word, 1, Integer::sum);
                }
            }
        }

        // Сортируем слова по убыванию частоты и выводим топ-10
        wordCount.entrySet().stream()
                .sorted(Map.Entry.<String, Integer>comparingByValue().reversed())
                .limit(10)
                .forEach(e -> System.out.println(e.getKey() + ": " + e.getValue()));
    }
}