package pr3;

public class task2_5_ConvertUnits {
    public static double convertUnits(double value, String fromUnit, String toUnit) {
        if (fromUnit.equals("т") && toUnit.equals("кг")) return value * 1000;
        if (fromUnit.equals("кг") && toUnit.equals("т")) return value / 1000;
        if (fromUnit.equals("м") && toUnit.equals("км")) return value / 1000;
        if (fromUnit.equals("км") && toUnit.equals("м")) return value * 1000;
        return value;
    }

    public static void main(String[] args) {
        System.out.println("5 т = " + convertUnits(5, "т", "кг") + " кг");
        System.out.println("5000 м = " + convertUnits(5000, "м", "км") + " км");
    }
}
// Статический метод convertUnits() конвертирует единицы измерения.
// Он не зависит от объекта, поэтому вызывается через имя класса.
// Внутри — простые проверки, какие единицы во что переводятся.
// Если пара единиц не поддерживается, значение возвращается без изменений.
