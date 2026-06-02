/**
 * Класс для поиска максимального элемента в матрице.
 * Каждая строка обрабатывается в отдельном потоке.
 */

/**
 * Вспомогательный класс, наследуемый от Thread.
 * Находит максимальный элемент в одной строке матрицы.
 */
class MaxThread extends Thread {
    private int[] row;   // Строка матрицы
    int max;             // Максимальный элемент в этой строке

    /**
     * Конструктор запоминает строку и устанавливает начальный максимум.
     */
    MaxThread(int[] row) {
        this.row = row;
        this.max = row[0];   // Первый элемент как начальный максимум
    }

    /**
     * Метод run выполняется в отдельном потоке.
     * Проходит по всем элементам строки и находит максимум.
     */
    public void run() {
        for (int val : row) {
            if (val > max) {
                max = val;   // Обнаружен новый максимум
            }
        }
    }
}

/**
 * Главный класс.
 * Создаёт матрицу, запускает поток для каждой строки,
 * затем собирает результаты и находит глобальный максимум.
 */
public class Maxel {
    public static void main(String[] args) throws InterruptedException {
        // Исходная матрица 4x4
        int[][] matrix = {
                {3, 8, 1, 9},
                {5, 12, 7, 4},
                {21, 2, 6, 10},
                {14, 3, 11, 5}
        };

        // Массив потоков (по одному на каждую строку)
        MaxThread[] threads = new MaxThread[matrix.length];

        // Запускаем поток для каждой строки
        for (int i = 0; i < matrix.length; i++) {
            threads[i] = new MaxThread(matrix[i]);
            threads[i].start();
        }

        // Собираем результаты: находим максимум среди всех потоков
        int globalMax = Integer.MIN_VALUE;   // Начальное значение — минимально возможное
        for (MaxThread t : threads) {
            t.join();                        // Ждём завершения потока
            if (t.max > globalMax) {
                globalMax = t.max;           // Обновляем глобальный максимум
            }
        }

        System.out.println("Максимальный элемент: " + globalMax);
    }
}