package pr3;

public class task2_8_Bonus {
    String name;
    int experienceYears;

    public task2_8_Bonus(String name, int experienceYears) {
        this.name = name;
        this.experienceYears = experienceYears;
    }

    public boolean isEligibleForBonus() {
        return experienceYears > 5;
    }

    public static void main(String[] args) {
        System.out.println(new task2_8_Bonus("Иван", 3).isEligibleForBonus());
        System.out.println(new task2_8_Bonus("Пётр", 10).isEligibleForBonus());
    }
}
// isEligibleForBonus() возвращает true, если опыт больше 5 лет.
// Метод простой, но показывает, как объект может отвечать на вопросы о себе.
// Возвращаемое значение можно использовать в условиях,
// например при начислении премии.
