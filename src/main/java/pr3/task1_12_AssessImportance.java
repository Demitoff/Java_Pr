package pr3;

public class task1_12_AssessImportance {
    double reserves;

    public task1_12_AssessImportance(double reserves) {
        this.reserves = reserves;
    }

    public String assessImportance() {
        if (reserves > 1000) return "Стратегическое";
        if (reserves >= 100) return "Значимое";
        return "Локальное";
    }

    public static void main(String[] args) {
        System.out.println(new task1_12_AssessImportance(3000).assessImportance());
        System.out.println(new task1_12_AssessImportance(500).assessImportance());
        System.out.println(new task1_12_AssessImportance(50).assessImportance());
    }
}
// Метод assessImportance() по величине запасов возвращает словесную оценку.
// Больше 1000 — «Стратегическое», от 100 до 1000 — «Значимое», меньше 100 — «Локальное».
// Это пример того, как объект сам классифицирует себя по своим данным,
// а вызывающему коду не нужно повторять эти условия.