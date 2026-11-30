package pr3;

public class task2_1_GeologicalSurvey {
    public double calculateReserves(double area, double density, double thickness) {
        return area * density * thickness;
    }

    public double estimateCost(double reserves, double extractionCostPerTon) {
        return reserves * extractionCostPerTon;
    }

    public static void main(String[] args) {
        task2_1_GeologicalSurvey g = new task2_1_GeologicalSurvey();
        double r = g.calculateReserves(100, 2.5, 10);
        System.out.println("Запасы: " + r);
        System.out.println("Стоимость: " + g.estimateCost(r, 1500));
    }
}
// Класс GeologicalSurvey содержит методы для расчёта запасов и стоимости разработки.
// calculateReserves() перемножает площадь, плотность и мощность пласта.
// estimateCost() умножает запасы на стоимость добычи одной тонны.
// Так вычислительная логика вынесена в отдельный класс.
