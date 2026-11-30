package pr3;

public class task2_7_Promote {
    String name;
    String position;
    int experienceYears;
    double salary;

    public task2_7_Promote(String name, String position, int experienceYears, double salary) {
        this.name = name;
        this.position = position;
        this.experienceYears = experienceYears;
        this.salary = salary;
    }

    public void promote() {
        position = "Старший " + position;
        salary *= 1.2;
    }

    public static void main(String[] args) {
        task2_7_Promote w = new task2_7_Promote("Иван", "Горнорабочий", 3, 60000);
        w.promote();
        System.out.println(w.position + " / " + w.salary);
    }
}
// Метод promote() повышает работника: меняет должность и увеличивает зарплату на 20%.
// Он изменяет состояние самого объекта — после вызова поля уже другие.
// Это пример поведения, встроенного в объект:
// повышение не делается снаружи, а выполняется самим работником.
