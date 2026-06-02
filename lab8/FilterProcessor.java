import java.util.List;
import java.util.stream.Collectors;

/**
 * Процессор фильтрации данных.
 * Оставляет только те записи, где возраст от 18 до 50 лет.
 */
public class FilterProcessor {

    /**
     * Фильтрует список строк по возрасту.
     * Каждая строка имеет формат "имя,возраст"
     * @param items входной список строк
     * @return отфильтрованный список
     */
    @DataProcessor("filter")
    public List<String> filterByAge(List<String> items) {
        return items.stream()
                .filter(item -> {
                    int age = Integer.parseInt(item.split(",")[1]);
                    return age > 18 && age < 50;
                })
                .collect(Collectors.toList());
    }
}