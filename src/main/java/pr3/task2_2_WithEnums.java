package pr3;

public class task2_2_WithEnums {
    enum RockType { IGNEOUS, SEDIMENTARY, METAMORPHIC }
    enum TerrainComplexity { EASY, MEDIUM, HARD }

    public double calculateReserves(double area, double density, double thickness,
                                    RockType rockType, TerrainComplexity complexity) {
        double base = area * density * thickness;
        double coef = switch (complexity) {
            case EASY -> 1.0;
            case MEDIUM -> 0.85;
            case HARD -> 0.7;
        };
        return base * coef;
    }

    public static void main(String[] args) {
        task2_2_WithEnums g = new task2_2_WithEnums();
        System.out.println(g.calculateReserves(100, 2.5, 10,
                RockType.SEDIMENTARY, TerrainComplexity.MEDIUM));
    }
}
// Метод расчёта дополнен параметрами: тип породы и сложность рельефа.
// Сложность влияет на коэффициент: лёгкий — 1.0, средний — 0.85, сложный — 0.7.
// Перечисления не дают передать случайное значение —
// компилятор примет только один из допустимых вариантов.