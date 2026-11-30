package pr3;

public class task2_11_ChainCtor {
    String name;
    String position;
    int experienceYears;
    double salary;

    public task2_11_ChainCtor(String name, String position, int experienceYears, double salary) {
        this.name = name;
        this.position = position;
        this.experienceYears = experienceYears;
        this.salary = salary;
    }

    public task2_11_ChainCtor(String name, String position) {
        this(name, position, 0, 50000);
    }

    public static void main(String[] args) {
        task2_11_ChainCtor w = new task2_11_ChainCtor("Олег", "Стажёр");
        System.out.println(w.name + " / " + w.position + " / " + w.experienceYears + " / " + w.salary);
    }
}
// Цепочка конструкторов: короткий конструктор вызывает полный через this(...).
// Он подставляет опыт 0 и зарплату 50000 по умолчанию.
// Так не нужно дублировать код инициализации полей,
// и все значения по умолчанию заданы в одном месте.
