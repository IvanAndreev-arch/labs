import java.lang.annotation.*;

/**
 * Пользовательская аннотация для пометки методов обработки данных.
 * Аннотация сохраняется во время выполнения (RUNTIME) и применяется к методам.
 */
@Retention(RetentionPolicy.RUNTIME)  // Аннотация доступна во время выполнения
@Target(ElementType.METHOD)          // Аннотация применяется только к методам
public @interface DataProcessor {
    String value() default "";       // Необязательный параметр для описания процессора
}