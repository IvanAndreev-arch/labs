import java.util.List;
import java.util.stream.Collectors;

/**
 * Процессор агрегации данных.
 * Группирует записи по первой букве имени и суммирует возраст.
 */
public class AggregateProcessor {

    /**
     * Группирует записи по первой букве имени и суммирует возраст.
     * Формат строки: "имя,возраст"
     * Результат: "буква : total age: сумма"
     * @param items входной список строк
     * @return список агрегированных строк
     */
    @DataProcessor("aggregate")
    public List<String> aggregateByFirstLetter(List<String> items) {
        return items.stream()
                .collect(Collectors.groupingBy(
                        item -> item.substring(0, 1),                    // Группировка по первой букве
                        Collectors.summingInt(item -> Integer.parseInt(item.split(",")[1]))  // Суммирование возраста
                ))
                .entrySet().stream()
                .map(e -> e.getKey() + " : total age: " + e.getValue())
                .collect(Collectors.toList());
    }
}