package pr3;

public class task2_3_Depletion {
    public double predictDepletionYears(double reserves, double annualProduction) {
        if (annualProduction <= 0) return Double.POSITIVE_INFINITY;
        return reserves / annualProduction;
    }

    public static void main(String[] args) {
        task2_3_Depletion d = new task2_3_Depletion();
        System.out.println("Лет хватит: " + d.predictDepletionYears(1000, 100));
    }
}
// Метод predictDepletionYears() делит запасы на годовую добычу и получает число лет.
// Если добыча равна нулю, метод возвращает бесконечность,
// чтобы избежать деления на ноль.
// Так можно прогнозировать, на сколько хватит месторождения.
