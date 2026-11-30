package pr3;

public class task1_1_NuberalDeposit {
    String name;
    String mineralType;
    double reserves;
    boolean isActive;

    public task1_1_NuberalDeposit (String name, String mineralType, double reserves, boolean isActive) {
        this.name = name;
        this.mineralType = mineralType;
        this.reserves = reserves;
        this.isActive = isActive;
    }

    public static void main(String[] args) {
        task1_1_NuberalDeposit d = new task1_1_NuberalDeposit("Самотлор", "Нефть", 3000, true);
        System.out.println(d.name + " / " + d.mineralType + " / " + d.reserves + " / " + d.isActive);
    }
}
// Класс — это шаблон, по которому создаются объекты
// Здесь описан класс месторождения с четырьмя полями и конструктором,
// который при создании объекта сразу задаёт все его характеристики
// Без конструктора пришлось бы заполнять поля вручную после создания