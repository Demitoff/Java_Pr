package pr3;

public class task1_3_ThreeObjects {
    String name;
    String mineralType;
    double reserves;
    boolean isActive;

    public task1_3_ThreeObjects(String name, String mineralType, double reserves, boolean isActive) {
        this.name = name;
        this.mineralType = mineralType;
        this.reserves = reserves;
        this.isActive = isActive;
    }

    public void displayInfo() {
        System.out.printf("%s / %s / %.1f / %s%n", name, mineralType, reserves,
                isActive ? "Активно" : "Законсервировано");
    }

    public static void main(String[] args) {
        new task1_3_ThreeObjects("Самотлор", "Нефть", 3000, true).displayInfo();
        new task1_3_ThreeObjects("Кузбасс", "Уголь", 500, true).displayInfo();
        new task1_3_ThreeObjects("Сухой Лог", "Золото", 50, false).displayInfo();
    }
}
// Здесь создаются три разных объекта одного класса — нефть, уголь и золото.
// Для каждого вызывается displayInfo(), и видно, что объекты независимы.
// Один класс — много объектов с разными данными:
// изменение одного объекта не влияет на остальные.
