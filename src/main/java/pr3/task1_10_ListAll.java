package pr3;

public class task1_10_ListAll {
    static class MineralDeposit {
        String name;
        double reserves;
        MineralDeposit(String name, double reserves) {
            this.name = name;
            this.reserves = reserves;
        }
        void displayInfo() {
            System.out.println(name + " — " + reserves + " млн т");
        }
    }

    MineralDeposit[] deposits = new MineralDeposit[10];
    int count = 0;

    void addDeposit(MineralDeposit d) {
        if (count < deposits.length) deposits[count++] = d;
    }

    public void listAllDeposits() {
        for (int i = 0; i < count; i++) {
            deposits[i].displayInfo();
        }
    }

    public static void main(String[] args) {
        task1_10_ListAll c = new task1_10_ListAll();
        c.addDeposit(new MineralDeposit("Самотлор", 3000));
        c.addDeposit(new MineralDeposit("Кузбасс", 500));
        c.listAllDeposits();
    }
}
// Метод listAllDeposits() перебирает массив и печатает каждое месторождение.
// Внутри используется displayInfo() самого месторождения.
// Так компания выводит полный список своих активов,
// а детали форматирования остаются в классе месторождения.
