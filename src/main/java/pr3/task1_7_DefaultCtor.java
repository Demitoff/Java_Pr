package pr3;

public class task1_7_DefaultCtor {
    String name;
    String mineralType;
    double reserves;
    boolean isActive;

    public task1_7_DefaultCtor() {
        this("Неизвестно", "Неизвестно", 0, false);
    }

    public task1_7_DefaultCtor(String name, String mineralType, double reserves, boolean isActive) {
        this.name = name;
        this.mineralType = mineralType;
        this.reserves = reserves;
        this.isActive = isActive;
    }

    public static void main(String[] args) {
        task1_7_DefaultCtor d = new task1_7_DefaultCtor();
        System.out.println(d.name + " / " + d.mineralType + " / " + d.reserves + " / " + d.isActive);
    }
}
// Конструктор по умолчанию не принимает параметров и задаёт полям безопасные значения.
// Он нужен, когда объект создаётся «пустым» и заполняется позже.
// Через this(...) он вызывает полный конструктор, подставляя значения по умолчанию:
// «Неизвестно» для строк, 0 для чисел и false для boolean.
