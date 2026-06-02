import java.util.*;
import java.util.concurrent.*;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Главный класс для управления обработкой данных.
 * Регистрирует процессоры, загружает данные, запускает многопоточную обработку и сохраняет результат.
 * Демонстрирует использование аннотаций, рефлексии, многопоточности и Stream API.
 */
public class DataManager {

    // Список зарегистрированных функций-обработчиков. Каждая функция принимает список строк и возвращает обработанный список.
    private List<Function<List<String>, List<String>>> processors = new ArrayList<>();

    // Хранилище данных, которые будут обрабатываться
    private List<String> data;

    /**
     * Регистрирует объект-обработчик.
     * С помощью рефлексии находит все методы, помеченные аннотацией DataProcessor,
     * и добавляет их в список процессоров для последующего вызова.
     *
     * @param processor объект, содержащий методы с аннотацией DataProcessor
     */
    public void registerDataProcessor(Object processor) {
        // Перебираем все объявленные методы объекта
        for (var method : processor.getClass().getDeclaredMethods()) {
            // Проверяем, есть ли на методе аннотация DataProcessor
            if (method.isAnnotationPresent(DataProcessor.class)) {
                // Разрешаем доступ к методу (даже если он private)
                method.setAccessible(true);
                // Создаём функцию, которая при вызове будет выполнять этот метод
                processors.add(list -> {
                    try {
                        // Вызываем метод и приводим результат к списку строк
                        @SuppressWarnings("unchecked")
                        List<String> result = (List<String>) method.invoke(processor, list);
                        return result;
                    } catch (Exception e) {
                        // Если произошла ошибка, оборачиваем её в RuntimeException
                        throw new RuntimeException(e);
                    }
                });
            }
        }
    }

    /**
     * Загружает данные из указанного источника.
     * В данной реализации используется тестовый набор данных (имитация загрузки из файла).
     *
     * @param source путь к источнику данных (в демонстрации не используется)
     */
    public void loadData(String source) {
        // Тестовые данные в формате "имя,возраст"
        data = Arrays.asList(
                "apple,25", "banana,5", "cherry,40", "date,10", "elderberry,60",
                "fig,20", "grape,15", "honeydew,35", "kiwi,8", "lemon,50"
        );
        System.out.println("Загружено строк: " + data.size());
    }

    /**
     * Запускает многопоточную обработку данных.
     * Каждый зарегистрированный процессор выполняется в отдельном потоке.
     * Результаты всех процессоров объединяются и сохраняются в поле data.
     */
    public void processData() {
        // Если нет данных или процессоров — ничего не делаем
        if (data == null || processors.isEmpty()) return;

        // Создаём пул потоков для параллельного выполнения процессоров
        ExecutorService executor = Executors.newFixedThreadPool(processors.size());

        // Список асинхронных задач (по одной на каждый процессор)
        List<CompletableFuture<List<String>>> futures = new ArrayList<>();

        // Для каждого процессора создаём асинхронную задачу
        for (var processor : processors) {
            CompletableFuture<List<String>> future = CompletableFuture.supplyAsync(() ->
                            // Обрабатываем данные: параллельно проходим по каждому элементу,
                            // применяем процессор к каждому элементу и собираем результаты
                            data.stream()
                                    .parallel()  // Параллельная обработка элементов
                                    .flatMap(line -> processor.apply(List.of(line)).stream())
                                    .collect(Collectors.toList()),
                    executor
            );
            futures.add(future);
        }

        // Ожидаем завершения всех задач и объединяем результаты
        data = futures.stream()
                .map(CompletableFuture::join)  // Ждём завершения каждой задачи
                .flatMap(List::stream)          // Объединяем все списки в один
                .collect(Collectors.toList());

        // Завершаем работу пула потоков
        executor.shutdown();
        System.out.println("Обработка завершена. Результатов: " + data.size());
    }

    /**
     * Сохраняет обработанные данные в указанное место.
     * В данной реализации данные выводятся в консоль (имитация сохранения в файл).
     *
     * @param destination путь для сохранения
     */
    public void saveData(String destination) {
        System.out.println("Сохранение в " + destination + ":");
        data.forEach(System.out::println);
    }
}