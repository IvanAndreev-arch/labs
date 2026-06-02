/**
 * Программа для вычисления среднего арифметического элементов массива.
 * Демонстрирует обработку исключений: выход за границы массива и нечисловые данные.
 */
public class ArrayAverage {
    public static void main(String[] args) {
        // Массив содержит числа и строку (не число)
        Object[] arr = {1, 2, "Не число", 4, 5};

        int sum = 0;
        int count = 0;

        try {
            // Ошибка: используется <= вместо < (выход за границу)
            for (int i = 0; i <= arr.length; i++) {
                if (i < arr.length && arr[i] instanceof Number) {
                    // Если элемент в пределах массива и является числом
                    sum += ((Number) arr[i]).intValue();
                    count++;
                } else if (i < arr.length) {
                    // Элемент в пределах массива, но не число
                    throw new NumberFormatException("Элемент " + arr[i] + " не число");
                }
            }
            // Вычисление и вывод среднего арифметического
            System.out.println("Среднее: " + (double) sum / count);

        } catch (ArrayIndexOutOfBoundsException e) {
            // Обработка выхода за границы массива
            System.out.println("Ошибка: выход за границы массива");

        } catch (NumberFormatException e) {
            // Обработка нечислового элемента
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}