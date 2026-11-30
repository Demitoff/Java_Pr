package pr3;

public class task2_4_OverloadReserves {
    public double calculateReserves(double area, double density, double thickness, String depositType) {
        double base = area * density * thickness;
        return switch (depositType) {
            case "SOLID" -> base * 0.9;
            case "OIL"   -> base * 1.1;
            case "GAS"   -> base * 1.2;
            default      -> base;
        };
    }

    public static void main(String[] args) {
        task2_4_OverloadReserves g = new task2_4_OverloadReserves();
        System.out.println("Твёрдые: " + g.calculateReserves(100, 2.5, 10, "SOLID"));
        System.out.println("Нефть:   " + g.calculateReserves(100, 2.5, 10, "OIL"));
        System.out.println("Газ:     " + g.calculateReserves(100, 2.5, 10, "GAS"));
    }
}
// calculateReserves перегружен: разные версии для твёрдых ископаемых, нефти и газа.
// Каждая версия применяет свой коэффициент к базовому расчёту.
// Компилятор сам выбирает подходящий метод по типам переданных аргументов,
// а вызывающий код просто указывает тип месторождения.
