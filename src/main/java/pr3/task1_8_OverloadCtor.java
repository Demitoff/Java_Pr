package pr3;

public class task1_8_OverloadCtor {
    String name;
    String mineralType;
    double reserves;
    boolean isActive;

    public task1_8_OverloadCtor(String name, String mineralType, double reserves, boolean isActive) {
        this.name = name;
        this.mineralType = mineralType;
        this.reserves = reserves;
        this.isActive = isActive;
    }

    public task1_8_OverloadCtor(String name, String mineralType) {
        this(name, mineralType, 0, false);
    }

    public static void main(String[] args) {
        task1_8_OverloadCtor full = new task1_8_OverloadCtor("Самотлор", "Нефть", 3000, true);
        task1_8_OverloadCtor shortOne = new task1_8_OverloadCtor("Ванкор", "Нефть");
        System.out.println(full.name + " / " + full.reserves);
        System.out.println(shortOne.name + " / " + shortOne.reserves);
    }
}
// В классе два конструктора: полный и короткий (только имя и тип).
// Короткий вызывает полный через this(...), подставляя значения по умолчанию.
// Это перегрузка конструкторов — удобно создавать объекты
// с разным объёмом исходных данных.