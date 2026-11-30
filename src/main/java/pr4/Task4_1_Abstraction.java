package pr4;

public class Task4_1_Abstraction {

    // Абстрактный класс это как шаблон для всех  объектов
    // У любого такого объекта есть имя и он умеет отдавать свой статус
    abstract static class EnergyFacility {
        protected String name;

        public EnergyFacility(String name) {
            this.name = name;
        }

        // Абстрактный метод, тут нет тела. Наследники обязаны его написать сами
        public abstract String getStatus();

        // А этот метод общий для всех. Он вызывает getStatus и выводит текст
        public void displayStatus() {
            IO.println("Статус " + name + " " + getStatus());
        }
    }

    static class NuclearReactor extends EnergyFacility {
        private double radiationLevel;

        public NuclearReactor(String name, double radiationLevel) {
            super(name); //вызов конструктора базового (родительского) класса
            this.radiationLevel = radiationLevel;
        }

        @Override
        public String getStatus() {
            return radiationLevel < 0.2 ? "Норма" : "Повышенный уровень радиации";
        }
    }

    static class GasPipeline extends EnergyFacility {
        private double pressure;

        public GasPipeline(String name, double pressure) {
            super(name);
            this.pressure = pressure;
        }

        @Override
        public String getStatus() {
            return (pressure >= 5 && pressure <= 10) ? "Норма" : "Аварийное давление";
        }
    }

    static class CoalMine extends EnergyFacility {
        private double methaneLevel;

        public CoalMine(String name, double methaneLevel) {
            super(name);
            this.methaneLevel = methaneLevel;
        }

        @Override
        public String getStatus() {
            return methaneLevel < 1.0 ? "Норма" : "Опасная концентрация метана";
        }
    }

    public static void main(String[] args) {
        // Массив базового типа хранит разные подтипы
        EnergyFacility[] facilities = {
                new NuclearReactor("Реактор-1", 0.15),
                new GasPipeline("Газопровод-Сибирь", 12.5),
                new CoalMine("Разрез-Восточный", 1.2)
        };

        // Просто проходим циклом и вызываем метод. Программа сама разберется, какой именно объект перед ней
        for (EnergyFacility facility : facilities) {
            facility.displayStatus();
        }
    }
}