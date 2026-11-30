package pr3;

public class task1_15_UseFindLargest {
    static class MineralDeposit {
        String name;
        double reserves;
        MineralDeposit(String name, double reserves) {
            this.name = name;
            this.reserves = reserves;
        }
        void displayInfo() {
            System.out.println(name + " — " + reserves + " млн т");
        }
    }

    static MineralDeposit findLargest(MineralDeposit[] arr) {
        MineralDeposit best = arr[0];
        for (MineralDeposit d : arr) if (d.reserves > best.reserves) best = d;
        return best;
    }

    public static void main(String[] args) {
        MineralDeposit[] arr = {
                new MineralDeposit("A", 300),
                new MineralDeposit("B", 1500),
                new MineralDeposit("C", 700)
        };
        MineralDeposit largest = findLargest(arr);
        System.out.println("Крупнейшее месторождение:");
        largest.displayInfo();
    }
}
// Здесь создаётся массив из трёх месторождений и вызывается статический метод поиска.
// Найденный объект выводится через displayInfo().
// Это демонстрация того, что метод возвращает объект,
// с которым дальше можно работать как с обычным экземпляром.
