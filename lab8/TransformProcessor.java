import java.util.List;
import java.util.stream.Collectors;

/**
 * Процессор преобразования данных.
 * Переводит имя в верхний регистр.
 */
public class TransformProcessor {

    /**
     * Преобразует имя в каждой строке в верхний регистр.
     * Формат строки: "имя,возраст"
     * Результат: "ИМЯ, возраст"
     * @param items входной список строк
     * @return преобразованный список
     */
    @DataProcessor("transform")
    public List<String> toUpperCase(List<String> items) {
        return items.stream()
                .map(item -> item.split(",")[0].toUpperCase() + ", " + item.split(",")[1])
                .collect(Collectors.toList());
    }
}