package pr3;

public class task1_14_FindLargest {
    static class MineralDeposit {
        String name;
        double reserves;
        MineralDeposit(String name, double reserves) {
            this.name = name;
            this.reserves = reserves;
        }
    }

    public static MineralDeposit findLargestDeposit(MineralDeposit[] deposits) {
        MineralDeposit best = deposits[0];
        for (MineralDeposit d : deposits) {
            if (d.reserves > best.reserves) best = d;
        }
        return best;
    }

    public static void main(String[] args) {
        MineralDeposit[] arr = {
                new MineralDeposit("A", 300),
                new MineralDeposit("B", 1500),
                new MineralDeposit("C", 700)
        };
        System.out.println("Крупнейшее: " + findLargestDeposit(arr).name);
    }
}
// Статический метод findLargestDeposit() ищет месторождение с максимальными запасами.
// Он не привязан к конкретному объекту — просто берёт массив и возвращает лучший элемент.
// Такой метод удобно вызывать как утилиту,
// не создавая экземпляр класса-месторождения.