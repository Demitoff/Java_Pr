package pr3;

public class task1_11_CompanyDemo {
    static class MineralDeposit {
        String name;
        MineralDeposit(String name) { this.name = name; }
        void displayInfo() { System.out.println("Месторождение: " + name); }
    }

    MineralDeposit[] deposits = new MineralDeposit[10];
    int count = 0;

    void addDeposit(MineralDeposit d) {
        if (count < deposits.length) deposits[count++] = d;
    }

    void listAllDeposits() {
        for (int i = 0; i < count; i++) deposits[i].displayInfo();
    }

    public static void main(String[] args) {
        task1_11_CompanyDemo company = new task1_11_CompanyDemo();
        company.addDeposit(new MineralDeposit("Самотлор"));
        company.addDeposit(new MineralDeposit("Кузбасс"));
        company.addDeposit(new MineralDeposit("Сухой Лог"));
        company.listAllDeposits();
    }
}
// Здесь собирается всё вместе: создаётся компания, в неё добавляются три месторождения,
// затем выводится их список.
// Демонстрирует типичный сценарий использования объектов:
// создать → наполнить данными → показать результат.
