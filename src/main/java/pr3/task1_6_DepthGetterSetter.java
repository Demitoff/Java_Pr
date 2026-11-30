package pr3;

public class task1_6_DepthGetterSetter {
    private double depth;

    public double getDepth() {
        return depth;
    }

    public void setDepth(double depth) {
        if (depth > 0) {
            this.depth = depth;
        } else {
            System.out.println("Ошибка: глубина должна быть > 0");
        }
    }

    public static void main(String[] args) {
        task1_6_DepthGetterSetter d = new task1_6_DepthGetterSetter();
        d.setDepth(1500);
        d.setDepth(-10);
        System.out.println("Глубина: " + d.getDepth());
    }
}
// Поле depth сделано private — снаружи его напрямую не изменить.
// Доступ идёт через getDepth() и setDepth(), причём сеттер проверяет,
// что глубина больше нуля, и не даёт записать некорректное значение.
// Это и есть инкапсуляция: данные защищены, доступ контролируется.
