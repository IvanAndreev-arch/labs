/**
 * Класс TeachingAssistant — наследник Student.
 * Ассистент преподавателя: одновременно студент и помощник.
 * Демонстрирует многоуровневое наследование.
 */
public class TeachingAssistant extends Student {
    // Дополнительные поля ассистента
    private String course;                // Курс, который ассистирует
    private String supervisingProfessor;  // Руководящий профессор
    private int maxWorkHours;             // Максимальная нагрузка в часах в неделю

    // Конструктор по умолчанию
    public TeachingAssistant() {
        super();
        this.course = "Не назначен";
        this.supervisingProfessor = "Не назначен";
        this.maxWorkHours = 20;
    }

    // Конструктор с параметрами — инициализирует все поля ассистента
    public TeachingAssistant(String name, int age, String address, String studentId,
                             String major, double gpa, String course,
                             String supervisingProfessor, int maxWorkHours) {
        super(name, age, address, studentId, major, gpa);
        this.course = course;
        this.supervisingProfessor = supervisingProfessor;
        this.maxWorkHours = maxWorkHours;
    }

    // Геттеры и сеттеры
    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public String getSupervisingProfessor() {
        return supervisingProfessor;
    }

    public void setSupervisingProfessor(String supervisingProfessor) {
        this.supervisingProfessor = supervisingProfessor;
    }

    public int getMaxWorkHours() {
        return maxWorkHours;
    }

    public void setMaxWorkHours(int maxWorkHours) {
        this.maxWorkHours = maxWorkHours;
    }

    // Реализация абстрактного метода getRole() — возвращает роль ассистента
    @Override
    public String getRole() {
        return "Ассистент преподавателя";
    }

    // Переопределение toString() — добавляем информацию об ассистировании
    @Override
    public String toString() {
        return super.toString() + ", Ассистирует на курсе: " + course +
                ", Руководитель: " + supervisingProfessor +
                ", Нагрузка: " + maxWorkHours + " ч/нед";
    }

    // Собственный метод assist — помощь преподавателю (без конкретной задачи)
    public void assist() {
        System.out.println(getName() + " помогает вести занятия по курсу \" " + course + "\"");
    }

    // Переопределение introduce() из класса Person
    @Override
    public void introduce() {
        System.out.println("Я ассистент преподавателя. Помогаю с курсом: " + course);
    }

    // Перегруженный метод assist — с указанием конкретной задачи
    public void assist(String task) {
        System.out.println(getName() + " выполняет задачу: " + task);
    }
}