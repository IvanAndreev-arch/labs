/**
 * Абстрактный класс Person — основа иерархии людей.
 * Демонстрирует: абстракцию, инкапсуляцию, статический счётчик.
 */
public abstract class Person {
    // Поля с модификатором private — инкапсуляция, скрытие данных
    private String name;
    private int age;
    private String address;

    // Статический счётчик всех созданных объектов Person (и наследников)
    protected static int totalPersons = 0;

    // Конструктор по умолчанию (вызывает основной конструктор с значениями по умолчанию)
    public Person() {
        this("Неизвестно", 0, "Не указан");
    }

    // Конструктор с параметрами — инициализирует все поля
    public Person(String name, int age, String address) {
        this.name = name;
        this.age = age;
        this.address = address;
        totalPersons++;  // Увеличиваем счётчик при каждом создании объекта
    }

    public void happybirthday() { }

    // Геттеры и сеттеры — обеспечивают контролируемый доступ к private полям
    public String getName() {
        return name;
    }

    public void setName(String name) { this.name = name; }

    public int getAge() { return age; }

    public void setAge(int age) { this.age = age; }

    public String getAddress() { return address; }

    public void setAddress(String address) { this.address = address; }

    // Статический метод — возвращает общее количество созданных объектов
    public static int getTotalPersons() {
        return totalPersons;
    }

    // Абстрактный метод — каждый наследник обязан его реализовать
    // Возвращает роль человека в системе (студент, преподаватель и т.д.)
    public abstract String getRole();

    // Переопределение метода toString() из класса Object
    @Override
    public String toString() {
        return "Роль: " + getName() +
                ", Имя: " + name +
                ", Возраст: " + age +
                ", Адрес: " + address;
    }

    // Перегруженный метод introduce (первая версия — без приветствия)
    public void introduce() {
        System.out.println("Я человек.");
    }

    // Перегруженный метод introduce (вторая версия — с приветствием)
    public void introduce(String greeting) {
        System.out.println(greeting + "! Меня зовут " + name);
    }
}