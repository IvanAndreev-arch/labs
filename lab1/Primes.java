/**
 * Программа для поиска простых чисел от 2 до 100
 */
public class Primes {
    public static void main(String[] args) {
        // Перебираем числа от 2 до 100
        for (int i = 2; i <= 100; i++) {
            if (isPrime(i)) {  // Если число простое — выводим
                System.out.print(i + " ");
            }
        }
    }

    /**
     * Метод проверяет, является ли число простым
     * @param n проверяемое число
     * @return true если простое, false если составное
     */
    public static boolean isPrime(int n) {
        // Проверяем делители от 2 до n-1
        for (int i = 2; i < n; i++) {
            if (n % i == 0) {  // Если делится без остатка — не простое
                return false;
            }
        }
        return true;  // Если делителей не нашли — простое
    }
}