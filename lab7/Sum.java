import java.util.Arrays;
import java.util.Random;

/**
 * Класс для вычисления суммы элементов массива в двух потоках.
 * Демонстрирует использование интерфейса Runnable.
 */

/**
 * Вспомогательный класс, реализующий Runnable.
 * Считает сумму элементов массива в заданном диапазоне.
 */
class SumRunnable implements Runnable {
    int sum;                  // Здесь будет результат суммы
    private int[] arr;        // Ссылка на общий массив
    private int start, end;   // Начальный и конечный индексы

    /**
     * Конструктор запоминает массив и границы для подсчёта.
     */
    SumRunnable(int[] arr, int start, int end) {
        this.arr = arr;
        this.start = start;
        this.end = end;
    }

    /**
     * Метод run выполняется в отдельном потоке.
     * Проходит по своей части массива и суммирует элементы.
     */
    public void run() {
        for (int i = start; i < end; i++) {
            sum += arr[i];
        }
    }
}

/**
 * Главный класс.
 * Создаёт массив, делит его на две части и запускает два потока для подсчёта суммы.
 */
public class Sum {
    public static void main(String[] args) throws InterruptedException {
        // Создаём массив из 20 случайных чисел от 1 до 100
        int[] arr = new Random().ints(20, 1, 100).toArray();
        System.out.println("Массив: " + Arrays.toString(arr));

        // Создаём задачи для двух половин массива
        SumRunnable task1 = new SumRunnable(arr, 0, arr.length / 2);
        SumRunnable task2 = new SumRunnable(arr, arr.length / 2, arr.length);

        // Создаём потоки и запускаем их
        Thread t1 = new Thread(task1);
        Thread t2 = new Thread(task2);
        t1.start();
        t2.start();

        // Главный поток ждёт завершения обоих потоков
        t1.join();
        t2.join();

        // Суммируем результаты из двух задач
        System.out.println("Сумма: " + (task1.sum + task2.sum));
    }
}