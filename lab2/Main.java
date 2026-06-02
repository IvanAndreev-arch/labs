/**
 * Главный класс для демонстрации работы системы.
 * Показывает все принципы ООП: создание объектов, полиморфизм, перегрузку, upcasting и downcasting.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("Демонстрация ООП на примере университета\n");

        // 1. Демонстрация создания объектов и счетчика
        System.out.println("1. Создание объектов");

        // Создаём студента
        Student student1 = new Student("Иван Петров", 20, "Москва, ул. Ленина 1",
                "S12345", "Прикладная математика", 4.8);

        // Создаём преподавателя
        Teacher teacher1 = new Teacher("Проф. Иванова", 45, "Москва, ул. Академическая 10",
                "T001", "Математический анализ", 120000);

        // Создаём ассистента преподавателя
        TeachingAssistant ta1 = new TeachingAssistant("Анна Смирнова", 23, "Москва, ул. Студенческая 5",
                "S67890", "Прикладная математика", 4.9,
                "Алгоритмы и структуры данных",
                "Проф. Иванова", 20);

        System.out.println("Всего создано объектов Person: " + Person.getTotalPersons() + "\n");

        // 2. Вывод информации об объектах (toString)
        System.out.println("2. Информация об объектах");
        System.out.println(student1);
        System.out.println(teacher1);
        System.out.println(ta1);
        System.out.println();

        // 3. Демонстрация геттеров и сеттеров
        System.out.println("3. Геттеры и сеттеры");
        student1.setAddress("Санкт-Петербург, Невский пр. 10");
        System.out.println("Новый адрес студента: " + student1.getAddress());
        System.out.println();

        // 4. Демонстрация полиморфизма (массив Person)
        System.out.println("4. Полиморфизм (массив Person)");
        Person[] people = new Person[3];
        people[0] = student1;
        people[1] = teacher1;
        people[2] = ta1;

        for (Person p : people) {
            System.out.println(p);
        }
        System.out.println();

        // 5. Демонстрация переопределения методов (introduce)
        System.out.println("5. Переопределение методов (introduce)");
        student1.introduce();
        teacher1.introduce();
        ta1.introduce();
        System.out.println();

        // 6. Демонстрация перегрузки методов
        System.out.println("6. Перегрузка методов");
        student1.introduce("Привет");
        ta1.assist();
        ta1.assist("Проверить домашние работы");
        System.out.println();

        // 7. Демонстрация собственных методов
        System.out.println("7. Собственные методы");
        student1.study();
        teacher1.teach();
        ta1.assist();
        System.out.println();

        // 8. Демонстрация instanceof
        System.out.println("8. Проверка типов через instanceof");
        System.out.println("ta1 является Student? " + (ta1 instanceof Student));
        System.out.println("ta1 является Person? " + (ta1 instanceof Person));
        System.out.println("ta1 является TeachingAssistant? " + (ta1 instanceof TeachingAssistant));
        System.out.println("teacher1 является Person? " + (teacher1 instanceof Person));
        System.out.println();

        // 9. Демонстрация upcasting и downcasting
        System.out.println("9. Upcasting и Downcasting");

        // Upcasting (автоматическое преобразование)
        Person personFromTA = ta1;
        Person personFromStudent = student1;
        Person personFromTeacher = teacher1;
        System.out.println("Upcasting выполнен успешно для всех трех типов");

        // Downcasting: Person к TeachingAssistant
        if (personFromTA instanceof TeachingAssistant) {
            TeachingAssistant taCast = (TeachingAssistant) personFromTA;
            System.out.println("Downcasting (Person к TA): " + taCast.getRole() + ", курс: " + taCast.getCourse());
        }

        // Downcasting: Person к Student
        if (personFromStudent instanceof Student) {
            Student sCast = (Student) personFromStudent;
            System.out.println("Downcasting (Person к Student): " + sCast.getRole() + ", специальность: " + sCast.getMajor());
        }

        // Downcasting: Person к Teacher
        if (personFromTeacher instanceof Teacher) {
            Teacher tCast = (Teacher) personFromTeacher;
            System.out.println("Downcasting (Person к Teacher): " + tCast.getRole() + ", кафедра: " + tCast.getDepartment());
        }

        System.out.println();

        // 10. Демонстрация работы со статическим счетчиком
        System.out.println("10. Статический счетчик");
        Student student2 = new Student("Елена Смирнова", 19, "Казань, ул. Гагарина 7",
                "S11111", "Математика", 4.5);
        TeachingAssistant ta2 = new TeachingAssistant("Дмитрий Козлов", 24, "Новосибирск, пр. Науки 12",
                "S22222", "Физика", 4.7,
                "Механика", "Проф. Соколов", 15);
        System.out.println("Создано еще 2 объекта");
        System.out.println("Всего создано объектов Person: " + Person.getTotalPersons());
    }
}