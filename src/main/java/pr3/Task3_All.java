package pr3;

public class Task3_All {

    //3_1
    // Перечисление (enum) — это набор фиксированных констант.
    // Оно ограничивает допустимые значения: статус может быть только одним из четырёх.
    // Это безопаснее, чем хранить статус как строку, где можно опечататься,
    // и удобнее, чем набор отдельных констант.
    enum MineStatusBasic { ACTIVE, CONSERVED, UNDER_DEVELOPMENT, CLOSED }

    //3_2
    // В перечисление добавлено поле description и конструктор.
    // Каждая константа создаётся с собственным описанием.
    // Так enum хранит не только имя, но и связанные с ним данные,
    // и описание можно получить через getDescription().
    enum MineStatusWithField {
        ACTIVE("Активно разрабатывается"),
        CONSERVED("Законсервировано"),
        UNDER_DEVELOPMENT("В стадии разработки"),
        CLOSED("Закрыто");

        private final String description;

        MineStatusWithField(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }

    //3_3
    // Перечисление содержит все четыре статуса с описаниями.
    // Константы инициализируются через конструктор при загрузке класса.
    // Метод values() позволяет перебрать все константы,
    // что удобно для вывода или проверок.
    enum MineStatusAll {
        ACTIVE("Активно разрабатывается"),
        CONSERVED("Законсервировано"),
        UNDER_DEVELOPMENT("В стадии разработки"),
        CLOSED("Закрыто");

        private final String description;

        MineStatusAll(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }

    //3_4
    // У каждой константы перечисления есть порядковый номер (ordinal),
    // который можно получить через ordinal().
    // Метод values() возвращает массив всех констант в порядке объявления.
    // Так можно пройтись по всем статусам и вывести их с номерами.
    enum MineStatusOrdinal { ACTIVE, CONSERVED, UNDER_DEVELOPMENT, CLOSED }

    //3_5
    // Каждая константа инициализируется своим описанием через конструктор.
    // Описание хранится в поле description и доступно через геттер.
    // Так enum одновременно играет роль справочника:
    // и значение статуса, и его человекочитаемый текст в одном месте.
    enum MineStatusDescriptions {
        ACTIVE("Активно разрабатывается"),
        CONSERVED("Законсервировано"),
        UNDER_DEVELOPMENT("В стадии разработки"),
        CLOSED("Закрыто");

        private final String description;

        MineStatusDescriptions(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }
    }

    //3_6
    // Метод isOperational() возвращает true только для ACTIVE и UNDER_DEVELOPMENT.
    // Внутри используется сравнение this с конкретными константами.
    // Так логика «действующий или нет» хранится внутри enum,
    // и вызывающему коду не нужно знать, какие статусы считаются рабочими.
    enum MineStatusOperational {
        ACTIVE("Активно разрабатывается"),
        CONSERVED("Законсервировано"),
        UNDER_DEVELOPMENT("В стадии разработки"),
        CLOSED("Закрыто");

        private final String description;

        MineStatusOperational(String description) {
            this.description = description;
        }

        public String getDescription() {
            return description;
        }

        public boolean isOperational() {
            return this == ACTIVE || this == UNDER_DEVELOPMENT;
        }
    }

    //3_7
    // Создаётся массив всех статусов через values().
    // Для каждого выводится описание и результат isOperational().
    // Это демонстрация того, что метод работает для всех констант,
    // и сразу видно, какие статусы считаются действующими.
    // (использует MineStatusOperational из 3_6)

    //3_8
    // Внешний класс MiningSite хранит название участка.
    // Внутри него объявлен нестатический внутренний класс ExplorationTeam.
    // Такой класс связан с конкретным объектом внешнего класса:
    // команда существует только в контексте своего участка.
    static class MiningSite {
        private String siteName;

        public MiningSite(String siteName) {
            this.siteName = siteName;
        }

        public String getSiteName() {
            return siteName;
        }

        class ExplorationTeam {
            private int teamSize;

            public ExplorationTeam(int teamSize) {
                this.teamSize = teamSize;
            }

            public int getTeamSize() {
                return teamSize;
            }
        }
    }

    //3_9
    // Внутренний нестатический класс создаётся через внешний объект:
    // site.new ExplorationTeam(12).
    // Такой объект имеет неявную ссылку на site и может использовать его поля.
    // Здесь создаётся участок и команда, после чего выводятся оба значения.
    // (использует MiningSite из 3_8)

    //3_10
    // Статический вложенный класс SafetyProtocol не требует внешнего объекта.
    // Он создаётся как обычный класс: new MiningSite.SafetyProtocol(...).
    // Такой класс удобен, когда он логически связан с внешним,
    // но не нуждается в доступе к его полям.
    static class MiningSiteWithProtocol {
        private String siteName;

        public MiningSiteWithProtocol(String siteName) {
            this.siteName = siteName;
        }

        public String getSiteName() {
            return siteName;
        }

        static class SafetyProtocol {
            private String protocolName;

            public SafetyProtocol(String protocolName) {
                this.protocolName = protocolName;
            }

            public String getProtocolName() {
                return protocolName;
            }
        }
    }

    //3_11
    // Локальный класс EnvironmentalMonitor объявлен внутри метода runMonitoring().
    // Он виден только там, где объявлен, и может использовать поля внешнего объекта.
    // Это удобно для вспомогательных классов,
    // которые нужны только в одном месте.
    static class MiningSiteLocal {
        private String siteName;

        public MiningSiteLocal(String siteName) {
            this.siteName = siteName;
        }

        public void runMonitoring() {
            class EnvironmentalMonitor {
                public void checkAirQuality() {
                    IO.println("Проверка воздуха на " + siteName + ": OK");
                }
            }
            new EnvironmentalMonitor().checkAirQuality();
        }
    }

    //3_12
    // Анонимный класс — это класс без имени, реализующий интерфейс «на месте».
    // Здесь он реализует Runnable и передаётся в отдельный поток.
    // После запуска main ждёт завершения потока через join().
    // Анонимные классы удобны для коротких одноразовых реализаций.
    static class MiningSiteAnonymous {
        private String siteName;

        public MiningSiteAnonymous(String siteName) {
            this.siteName = siteName;
        }

        public void runMonitoring() {
            Runnable task = new Runnable() {
                @Override
                public void run() {
                    IO.println("Мониторинг окружающей среды завершён");
                }
            };
            Thread thread = new Thread(task);
            thread.start();
            try {
                thread.join();
            } catch (InterruptedException ignored) {
            }
        }
    }

    //3_13
    // Абстрактный класс ExtractionMethod задаёт «шаблон» способа добычи.
    // В нём объявлен абстрактный метод calculateEfficiency(),
    // который обязан реализовать каждый подкласс.
    // Так можно описать общий контракт,
    // а конкретную формулу оставить наследникам.
    abstract static class ExtractionMethod {
        public abstract double calculateEfficiency(double reserves);
    }

    //3_14
    // Два подкласса реализуют абстрактный метод по-своему:
    // открытая добыча возвращает 0,8 от запасов,
    // подземная — 0,6 от запасов.
    // Так один и тот же вызов даёт разный результат в зависимости от типа объекта.
    static class OpenPitMining extends ExtractionMethod {
        @Override
        public double calculateEfficiency(double reserves) {
            return 0.8 * reserves;
        }
    }

    static class UndergroundMining extends ExtractionMethod {
        @Override
        public double calculateEfficiency(double reserves) {
            return 0.6 * reserves;
        }
    }

    //3_15
    // Создаётся массив из двух разных способов добычи.
    // В цикле вызывается один и тот же метод calculateEfficiency(),
    // но каждый объект выполняет свою реализацию.
    // Это и есть полиморфизм: один вызов — разное поведение в зависимости от класса.
    // (использует ExtractionMethod, OpenPitMining, UndergroundMining)

    // ================== ТОЧКА ВХОДА ==================
    public static void main(String[] args) {

        IO.println("=== 3_1. Базовое перечисление ===");
        MineStatusBasic basic = MineStatusBasic.ACTIVE;
        IO.println(basic);

        IO.println("\n=== 3_2. Enum с полем и конструктором ===");
        IO.println(MineStatusWithField.ACTIVE.getDescription());

        IO.println("\n=== 3_3. Все статусы с описаниями ===");
        for (MineStatusAll s : MineStatusAll.values()) {
            IO.println(s + " — " + s.getDescription());
        }

        IO.println("\n=== 3_4. Порядковые номера констант ===");
        for (MineStatusOrdinal s : MineStatusOrdinal.values()) {
            IO.println(s.ordinal() + ": " + s);
        }

        IO.println("\n=== 3_5. Описания отдельных статусов ===");
        IO.println(MineStatusDescriptions.CONSERVED.getDescription());
        IO.println(MineStatusDescriptions.UNDER_DEVELOPMENT.getDescription());

        IO.println("\n=== 3_6. isOperational() ===");
        IO.println("ACTIVE: " + MineStatusOperational.ACTIVE.isOperational());
        IO.println("CLOSED: " + MineStatusOperational.CLOSED.isOperational());

        IO.println("\n=== 3_7. Проверка isOperational() для всех статусов ===");
        for (MineStatusOperational s : MineStatusOperational.values()) {
            IO.println(s + " — " + s.getDescription()
                    + " | действующий: " + s.isOperational());
        }

        IO.println("\n=== 3_8. Внутренний класс ExplorationTeam ===");
        MiningSite site = new MiningSite("Участок №1");
        IO.println("Участок: " + site.getSiteName());

        IO.println("\n=== 3_9. Создание объекта внутреннего класса ===");
        MiningSite.ExplorationTeam team = site.new ExplorationTeam(12);
        IO.println("Участок: " + site.getSiteName()
                + ", команда: " + team.getTeamSize() + " чел.");

        IO.println("\n=== 3_10. Статический вложенный класс SafetyProtocol ===");
        MiningSiteWithProtocol.SafetyProtocol protocol =
                new MiningSiteWithProtocol.SafetyProtocol("ПБ-01");
        IO.println("Протокол: " + protocol.getProtocolName());

        IO.println("\n=== 3_11. Локальный класс EnvironmentalMonitor ===");
        new MiningSiteLocal("Участок №1").runMonitoring();

        IO.println("\n=== 3_12. Анонимный класс Runnable ===");
        new MiningSiteAnonymous("Участок №1").runMonitoring();

        IO.println("\n=== 3_13–3_15. Абстрактный класс и полиморфизм ===");
        ExtractionMethod[] methods = { new OpenPitMining(), new UndergroundMining() };
        double reserves = 500;
        for (ExtractionMethod m : methods) {
            IO.println(m.getClass().getSimpleName()
                    + ": " + m.calculateEfficiency(reserves));
        }
    }
}