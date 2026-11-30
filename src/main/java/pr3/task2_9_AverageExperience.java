package pr3;

public class task2_9_AverageExperience {
    static class MineWorker {
        int experienceYears;
        MineWorker(int experienceYears) { this.experienceYears = experienceYears; }
    }

    public static double averageExperience(MineWorker[] workers) {
        int sum = 0;
        for (MineWorker w : workers) sum += w.experienceYears;
        return (double) sum / workers.length;
    }

    public static void main(String[] args) {
        MineWorker[] arr = { new MineWorker(3), new MineWorker(10), new MineWorker(6) };
        System.out.println("Средний опыт: " + averageExperience(arr));
    }
}
// Статический метод averageExperience() считает средний опыт по массиву работников.
// Он не привязан к конкретному работнику, поэтому статический.
// Суммирует опыт и делит на количество элементов.
// Так групповую статистику можно получить без создания «главного» объекта.
