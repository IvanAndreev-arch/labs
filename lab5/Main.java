import java.util.regex.*;

/**
 * Лабораторная работа №5: Регулярные выражения.
 * Программа демонстрирует поиск чисел, проверку пароля,
 * поиск заглавной буквы после строчной, проверку IP-адресов,
 * поиск слов по заданной букве.
 */
public class Main {
    public static void main(String[] args) {

        // Задание 1: Поиск чисел в тексте
        System.out.println("Задание 1: Поиск чисел");
        findNumbers("The price of the product is $19.99, other values: 100, 3.14, 42 and 0.5");
        System.out.println();

        // Задание 2: Проверка пароля
        System.out.println("Задание 2: Проверка пароля");
        checkPassword("Pass1234");
        checkPassword("weak");
        checkPassword("NoDigits");
        checkPassword("nouppercase123");
        checkPassword("ValidPass1");
        checkPassword("TooLongPassword12345");
        System.out.println();

        // Задание 3: Поиск заглавной буквы после строчной
        System.out.println("Задание 3: Заглавная после строчной");
        highlightCapitalAfterLower("Пример текста: тестМир, текстПрограмма, пример abc def xyz");
        System.out.println();

        // Задание 4: Проверка IP-адреса
        System.out.println("Задание 4: Проверка IP-адреса");
        checkIP("192.168.1.1");
        checkIP("0.0.0.0");
        checkIP("255.255.255.255");
        checkIP("256.1.1.1");
        checkIP("10.0.0.1");
        checkIP("999.999.999.999");
        checkIP("192.168.1");
        System.out.println();

        // Задание 5: Поиск слов по заданной букве
        System.out.println("Задание 5: Поиск слов по букве");
        findWordsStartingWith("Java программирование язык Java программист javascript", 'j');
        findWordsStartingWith("Apple Banana Apricot Grape Avocado", 'A');
        findWordsStartingWith("Cat Dog Car Cow", 'c');
    }

    /**
     * Задание 1: Поиск всех чисел в тексте (целые и дробные)
     * Регулярное выражение: \\d+(\\.\\d+)? — цифры, возможно с дробной частью
     */
    static void findNumbers(String text) {
        System.out.println("Текст: " + text);
        Pattern pattern = Pattern.compile("\\d+(\\.\\d+)?");
        Matcher matcher = pattern.matcher(text);

        boolean found = false;
        while (matcher.find()) {
            System.out.println("Найдено число: " + matcher.group());
            found = true;
        }
        if (!found) {
            System.out.println("Числа не найдены");
        }
    }

    /**
     * Задание 2: Проверка корректности пароля
     * Требования: длина от 8 до 16 символов, хотя бы одна заглавная буква и одна цифра
     * Регулярное выражение: ^(?=.*[A-Z])(?=.*\\d)[A-Za-z\\d]{8,16}$
     */
    static void checkPassword(String password) {
        // (?=.*[A-Z]) — проверка наличия заглавной буквы
        // (?=.*\\d) — проверка наличия цифры
        // [A-Za-z\\d]{8,16} — только латинские буквы и цифры, длина 8-16
        boolean valid = password.matches("^(?=.*[A-Z])(?=.*\\d)[A-Za-z\\d]{8,16}$");

        if (valid) {
            System.out.println("Пароль \"" + password + "\" -> КОРРЕКТНЫЙ");
        } else {
            System.out.println("Пароль \"" + password + "\" -> НЕКОРРЕКТНЫЙ");
        }
    }

    /**
     * Задание 3: Поиск заглавной буквы после строчной и выделение их знаками «!»
     * (Регулярное выражение в текущем коде требует доработки)
     */
    static void highlightCapitalAfterLower(String text) {
        System.out.println("Исходный текст: " + text);
        // Шаблон для поиска строчной буквы, за которой сразу идёт заглавная
        Pattern pattern = Pattern.compile("([a-zа-я])([A-ZА-Я])");
        Matcher matcher = pattern.matcher(text);
        // Замена на: строчная + ! + заглавная + !
        String result = matcher.replaceAll("$1!$2!");
        System.out.println("Результат: " + result);
    }

    /**
     * Задание 4: Проверка корректности IP-адреса
     * Каждый октет от 0 до 255, разделён точками
     */
    static void checkIP(String ip) {
        // Регулярное выражение для каждого октета:
        // 25[0-5] — 250-255
        // 2[0-4][0-9] — 200-249
        // 1[0-9]{2} — 100-199
        // [1-9][0-9] — 10-99
        // [0-9] — 0-9
        boolean valid = ip.matches("^(25[0-5]|2[0-4][0-9]|1[0-9]{2}|[1-9][0-9]|[0-9])\\." +
                "(25[0-5]|2[0-4][0-9]|1[0-9]{2}|[1-9][0-9]|[0-9])\\." +
                "(25[0-5]|2[0-4][0-9]|1[0-9]{2}|[1-9][0-9]|[0-9])\\." +
                "(25[0-5]|2[0-4][0-9]|1[0-9]{2}|[1-9][0-9]|[0-9])$");

        if (valid) {
            System.out.println("IP-адрес \"" + ip + "\" -> КОРРЕКТНЫЙ");
        } else {
            System.out.println("IP-адрес \"" + ip + "\" -> НЕКОРРЕКТНЫЙ");
        }
    }

    /**
     * Задание 5: Поиск всех слов, начинающихся с заданной буквы
     * Используется граница слова \\b и флаг CASE_INSENSITIVE
     */
    static void findWordsStartingWith(String text, char letter) {
        System.out.println("Текст: " + text);
        System.out.println("Слова на букву \"" + letter + "\"");

        // \\b — граница слова, letter — заданная буква, [a-zA-Zа-яА-я]* — остальные буквы, \\b — граница слова
        Pattern pattern = Pattern.compile("\\b" + letter + "[a-zA-Zа-яА-я]*\\b", Pattern.CASE_INSENSITIVE);
        Matcher matcher = pattern.matcher(text);

        boolean found = false;
        while (matcher.find()) {
            System.out.print(matcher.group() + " ");
            found = true;
        }

        if (!found) {
            System.out.print("слова не найдены");
        }
        System.out.println();
    }
}