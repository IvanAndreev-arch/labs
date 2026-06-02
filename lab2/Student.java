/**
 * Класс Student — наследник Person.
 * Добавляет специфичные для студента поля и методы.
 */
public class Student extends Person {
    // Дополнительные поля, характерные только для студента
    private String studentId; // Номер студенческого билета
    private String major;     // Специальность
    private double gpa;       // Средний балл (GPA)

    // Конструктор по умолчанию — инициализация значениями-заглушками
    public Student() {
        super();
        this.studentId = "00000";
        this.major = "Не определена";
        this.gpa = 0.0;
    }

    // Конструктор с параметрами — инициализирует все поля студента
    public Student(String name, int age, String address, String studentId, String major, double gpa) {
        super(name, age, address); // Вызов конструктора родительского класса Person
        this.studentId = studentId;
        this.major = major;
        this.gpa = gpa;
    }

    // Геттеры и сеттеры для дополнительных полей
    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public double getGpa() {
        return gpa;
    }

    public void setGpa(double gpa) {
        this.gpa = gpa;
    }

    // Реализация абстрактного метода getRole() из класса Person
    @Override
    public String getRole() {
        return "Студент";
    }

    // Переопределение метода toString() — добавляем студенческую информацию
    @Override
    public String toString() {
        return super.toString() + ", Студ. билет: " + studentId +
                ", Специальность: " + major + ", GPA: " + gpa;
    }

    // Собственный метод студента — учиться
    public void study() {
        System.out.println(getName() + " учится по специальности \" " + major + " \"");
    }

    // Переопределение метода introduce() из класса Person
    @Override
    public void introduce() {
        System.out.println("Я студент. Мой номер студенческого: " + studentId);
    }
}