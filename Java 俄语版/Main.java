import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        StepCalculator calculator = new StepCalculator();

        if (!calculator.readStepsFromFile()) {
            System.out.println("❌ Программа не может продолжать работу, пожалуйста, сначала решите проблему с чтением файла!");
            return;
        }

        Scanner scanner = new Scanner(System.in);
        while (true) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    handleAnnualAverage(calculator);
                    break;
                case "2":
                    handleHalfYearAverage(calculator, scanner);
                    break;
                case "3":
                    handleMaxStepDay(calculator);
                    break;
                case "4":
                    handleMinStepDay(calculator);
                    break;
                case "5":
                    handleCountExceedN(calculator, scanner);
                    break;
                case "6":
                    handleMonthlyAverages(calculator);
                    break;
                case "7":
                    System.out.println("👋 Программа завершена, спасибо за использование!");
                    scanner.close();
                    return;
                default:
                    System.out.println("❌ Неверный выбор, пожалуйста, введите число от 1 до 7!");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n===== Меню калькулятора шагов =====");
        System.out.println("1. Вычислить среднее количество шагов за год");
        System.out.println("2. Вычислить среднее количество шагов за полугодие");
        System.out.println("3. Найти день с максимальным количеством шагов");
        System.out.println("4. Найти день с минимальным количеством шагов");
        System.out.println("5. Посчитать количество дней с количеством шагов больше N");
        System.out.println("6. Показать среднее количество шагов за каждый месяц");
        System.out.println("7. Выйти из программы");
        System.out.print("Выберите операцию (1-7): ");
    }

    private static void handleAnnualAverage(StepCalculator calculator) {
        double annualAvg = calculator.calculateAnnualAverage();
        System.out.printf("✅ Среднее количество шагов за год: %.2f%n", annualAvg);

        if (calculator.writeAnnualAverageToMeanTxt(annualAvg)) {
            System.out.println("✅ Среднее значение за год записано в файл mean.txt!");
        } else {
            System.out.println("❌ Ошибка при записи в файл mean.txt!");
        }
    }

    private static void handleHalfYearAverage(StepCalculator calculator, Scanner scanner) {
        try {
            System.out.print("Введите тип полугодия (1=первое полугодие, 2=второе полугодие): ");
            int half = Integer.parseInt(scanner.nextLine().trim());

            if (half != 1 && half != 2) {
                System.out.println("❌ Неверный ввод, можно вводить только 1 или 2!");
                return;
            }

            double halfAvg = calculator.calculateHalfYearAverage(half);
            String halfName = (half == 1) ? "первое полугодие (январь-июнь)" : "второе полугодие (июль-декабрь)";
            System.out.printf("✅ Среднее количество шагов за %s: %.2f%n", halfName, halfAvg);
        } catch (NumberFormatException e) {
            System.out.println("❌ Ошибка формата ввода! Пожалуйста, введите целое число 1 или 2.");
        }
    }

    private static void handleMaxStepDay(StepCalculator calculator) {
        System.out.println(calculator.findMaxStepDay());
    }

    private static void handleMinStepDay(StepCalculator calculator) {
        System.out.println(calculator.findMinStepDay());
    }

    private static void handleCountExceedN(StepCalculator calculator, Scanner scanner) {
        try {
            System.out.print("Введите порог количества шагов N: ");
            int n = Integer.parseInt(scanner.nextLine().trim());

            int count = calculator.countDaysExceedingN(n);
            System.out.printf("✅ Количество дней в году с количеством шагов больше %d: %d%n", n, count);
        } catch (NumberFormatException e) {
            System.out.println("❌ Ошибка формата ввода! Пожалуйста, введите целое число.");
        }
    }

    private static void handleMonthlyAverages(StepCalculator calculator) {
        double[] monthlyAverages = calculator.calculateMonthlyAverages();
        String[] monthNames = {"Январь", "Февраль", "Март", "Апрель", "Май", "Июнь", "Июль", "Август", "Сентябрь", "Октябрь", "Ноябрь", "Декабрь"};

        System.out.println("\n===== Среднее количество шагов за каждый месяц =====");
        for (int i = 0; i < 12; i++) {
            System.out.printf("%s：%.2f%n", monthNames[i], monthlyAverages[i]);
        }
    }
}
