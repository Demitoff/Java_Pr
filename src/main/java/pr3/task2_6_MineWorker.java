package pr3;

public class task2_6_MineWorker {
    String name;
    String position;
    int experienceYears;
    double salary;

    public task2_6_MineWorker(String name, String position, int experienceYears, double salary) {
        this.name = name;
        this.position = position;
        this.experienceYears = experienceYears;
        this.salary = salary;
    }

    public static void main(String[] args) {
        task2_6_MineWorker w = new task2_6_MineWorker("Иван", "Горнорабочий", 3, 60000);
        System.out.println(w.name + " / " + w.position + " / " + w.experienceYears + " / " + w.salary);
    }
}
// Класс MineWorker описывает работника шахты: имя, должность, опыт и зарплату.
// Все поля задаются через конструктор с параметрами.
// Так объект сразу создаётся с полными данными,
// без ручного заполнения каждого поля после new.
