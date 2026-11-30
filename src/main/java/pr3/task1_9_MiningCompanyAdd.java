package pr3;

public class task1_9_MiningCompanyAdd {
    static class MineralDeposit {
        String name;
        MineralDeposit(String name) { this.name = name; }
    }

    MineralDeposit[] deposits = new MineralDeposit[10];
    int count = 0;

    public void addDeposit(MineralDeposit deposit) {
        if (count < deposits.length) {
            deposits[count++] = deposit;
        }
    }

    public static void main(String[] args) {
        task1_9_MiningCompanyAdd company = new task1_9_MiningCompanyAdd();
        company.addDeposit(new MineralDeposit("Самотлор"));
        company.addDeposit(new MineralDeposit("Кузбасс"));
        System.out.println("Добавлено: " + company.count);
    }
}
// Класс MiningCompany хранит массив месторождений и умеет добавлять новое.
// Метод addDeposit() кладёт объект в массив и увеличивает счётчик count.
// Так компания «накапливает» месторождения,
// а массив и счётчик — её внутренние данные.