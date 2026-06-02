/**
 * Программа для проверки строк на палиндром
 * Палиндром — строка, которая читается одинаково слева направо и справа налево
 * Примеры: madam, racecar, kayak
 */
public class Palindrome {
    public static void main(String[] args) {
        // Перебираем все аргументы командной строки
        for (int i = 0; i < args.length; i++) {
            String s = args[i];
            if (isPalindrome(s)) {
                System.out.println(s + " - это палиндром");
            } else {
                System.out.println(s + " - это не палиндром");
            }
        }
    }

    /**
     * Переворачивает строку задом наперёд
     * @param s исходная строка
     * @return перевёрнутая строка
     */
    public static String reverseString(String s) {
        String reversed = "";
        // Идём от последнего символа к первому
        for (int i = s.length() - 1; i >= 0; i--) {
            reversed = reversed + s.charAt(i);  // Добавляем символ в конец
        }
        return reversed;
    }

    /**
     * Проверяет, является ли строка палиндромом
     * @param s проверяемая строка
     * @return true если палиндром, false если нет
     */
    public static boolean isPalindrome(String s) {
        String reversed = reverseString(s);  // Переворачиваем строку
        return s.equals(reversed);           // Сравниваем с оригиналом
    }
}