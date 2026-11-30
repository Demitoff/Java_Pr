package pr3;

public class task1_4_StaticCounter {
    String name;
    static int totalDeposits = 0;

    public task1_4_StaticCounter(String name) {
        this.name = name;
        totalDeposits++;
    }

    public static void main(String[] args) {
        new task1_4_StaticCounter("A");
        new task1_4_StaticCounter("B");
        new task1_4_StaticCounter("C");
        System.out.println("Создано: " + totalDeposits);
    }
}
// Статическое поле totalDeposits принадлежит не объекту, а самому классу.
// Оно общее для всех экземпляров, поэтому увеличение в конструкторе
// работает как счётчик созданных объектов.
// Так можно узнать, сколько всего месторождений было создано.