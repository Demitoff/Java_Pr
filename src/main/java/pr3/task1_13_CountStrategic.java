package pr3;

public class task1_13_CountStrategic {
    static class MineralDeposit {
        double reserves;
        MineralDeposit(double reserves) { this.reserves = reserves; }
        String assessImportance() {
            if (reserves > 1000) return "Стратегическое";
            if (reserves >= 100) return "Значимое";
            return "Локальное";
        }
    }

    MineralDeposit[] deposits = new MineralDeposit[10];
    int count = 0;

    void add(MineralDeposit d) {
        if (count < deposits.length) deposits[count++] = d;
    }

    public int countStrategic() {
        int c = 0;
        for (int i = 0; i < count; i++) {
            if ("Стратегическое".equals(deposits[i].assessImportance())) c++;
        }
        return c;
    }

    public static void main(String[] args) {
        task1_13_CountStrategic company = new task1_13_CountStrategic();
        company.add(new MineralDeposit(3000));
        company.add(new MineralDeposit(500));
        company.add(new MineralDeposit(50));
        System.out.println("Стратегических: " + company.countStrategic());
    }
}
// Компания перебирает свои месторождения и считает, сколько из них стратегические.
// Для проверки используется assessImportance() самого месторождения.
// Так логика классификации остаётся внутри месторождения,
// а компания просто суммирует результаты.