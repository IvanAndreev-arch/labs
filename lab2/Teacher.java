/**
 * Класс Teacher — наследник Person.
 * Представляет преподавателя с его специфическими полями и методами.
 */
public class Teacher extends Person {
    // Дополнительные поля преподавателя
    private String employeeId; // Табельный номер (уникальный идентификатор)
    private String department; // Название кафедры
    private double salary;     // Зарплата

    // Конструктор по умолчанию
    public Teacher() {
        super();
        this.employeeId = "T00000";
        this.department = "Общая кафедра";
        this.salary = 0.0;
    }

    // Конструктор с параметрами
    public Teacher(String name, int age, String address, String employeeId, String department, double salary) {
        super(name, age, address);
        this.employeeId = employeeId;
        this.department = department;
        this.salary = salary;
    }

    // Геттеры и сеттеры
    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    // Реализация абстрактного метода getRole()
    @Override
    public String getRole() {
        return "Преподаватель";
    }

    // Переопределение toString() — добавляем информацию о преподавателе
    @Override
    public String toString() {
        return super.toString() + ", Таб. номер: " + employeeId +
                ", Кафедра: " + department + ", Запрета: $" + salary;
    }

    // Переопределение метода introduce()
    @Override
    public void introduce() {
        System.out.println("Я преподаватель. Преподаю на кафедре \"" + getDepartment() + "\"");
    }

    // Собственный метод преподавателя — учить
    public void teach() {
        System.out.println(getName() + " преподаёт на кафедре \"" + department + "\"");
    }
}