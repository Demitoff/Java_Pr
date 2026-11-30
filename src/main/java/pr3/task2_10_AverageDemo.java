package pr3;

public class task2_10_AverageDemo {
    static class MineWorker {
        String name;
        int experienceYears;
        MineWorker(String name, int experienceYears) {
            this.name = name;
            this.experienceYears = experienceYears;
        }
    }

    static double averageExperience(MineWorker[] workers) {
        int sum = 0;
        for (MineWorker w : workers) sum += w.experienceYears;
        return (double) sum / workers.length;
    }

    public static void main(String[] args) {
        MineWorker[] workers = {
                new MineWorker("Иван", 3),
                new MineWorker("Пётр", 10),
                new MineWorker("Анна", 6)
        };
        System.out.println("Средний опыт: " + averageExperience(workers));
    }
}
// Здесь создаётся массив из трёх работников и вызывается averageExperience().
// Результат выводится на экран.
// Показывает типичный сценарий: есть группа объектов — есть общая статистика,
// которую можно посчитать одним статическим методом.
