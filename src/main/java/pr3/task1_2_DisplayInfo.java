package pr3;

public class task1_2_DisplayInfo {
    String name;
    String mineralType;
    double reserves;
    boolean isActive;

    public task1_2_DisplayInfo(String name, String mineralType, double reserves, boolean isActive) {
        this.name = name;
        this.mineralType = mineralType;
        this.reserves = reserves;
        this.isActive = isActive;
    }

    public void displayInfo() {
        String status = isActive ? "Активно" : "Законсервировано";
        System.out.printf("Месторождение: %s, Тип: %s, Запасы: %.1f млн т, Статус: %s%n",
                name, mineralType, reserves, status);
    }

    public static void main(String[] args) {
        task1_2_DisplayInfo d = new task1_2_DisplayInfo("Самотлор", "Нефть", 3000, true);
        d.displayInfo();
    }
}
// В класс добавлен метод displayInfo(), который печатает данные о месторождении
// Метод использует поля объекта и переводит boolean в понятный текст
// Так объект сам умеет «рассказывать» о своём состоянии,
// а вызывающему коду не нужно знать, как именно хранятся данные