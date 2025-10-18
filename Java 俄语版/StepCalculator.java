import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class StepCalculator {
    private final int[] MONTH_DAYS = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
    private int[] dailySteps;

    public boolean readStepsFromFile() {
        dailySteps = new int[365];
        File file = new File("steps.txt");

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            int dayIndex = 0;

            while ((line = reader.readLine()) != null && dayIndex < 365) {
                line = line.trim();
                if (line.isEmpty()) continue;

                dailySteps[dayIndex] = Integer.parseInt(line);
                dayIndex++;
            }

            if (dayIndex < 365) {
                System.out.println("⚠️ Предупреждение: в файле steps.txt недостаточно данных для 365 дней, результаты вычислений могут быть неточными!");
            }
            return true;

        } catch (FileNotFoundException e) {
            System.err.println("❌ Ошибка: файл steps.txt не найден (сначала запустите StepFileGenerator)");
        } catch (NumberFormatException e) {
            System.err.println("❌ Ошибка: в файле steps.txt содержатся нечисловые данные (" + e.getMessage() + ")");
        } catch (IOException e) {
            System.err.println("❌ Ошибка при чтении файла: " + e.getMessage());
        }
        return false;
    }

    public double[] calculateMonthlyAverages() {
        double[] monthlyAverages = new double[12];
        int currentDay = 0;

        for (int month = 0; month < 12; month++) {
            int daysInMonth = MONTH_DAYS[month];
            int monthlyTotal = 0;

            for (int i = 0; i < daysInMonth && currentDay < 365; i++) {
                monthlyTotal += dailySteps[currentDay];
                currentDay++;
            }

            monthlyAverages[month] = (double) monthlyTotal / daysInMonth;
        }
        return monthlyAverages;
    }

    public double calculateAnnualAverage() {
        if (dailySteps == null) return 0.0;

        int annualTotal = 0;
        for (int steps : dailySteps) {
            annualTotal += steps;
        }
        return (double) annualTotal / 365.0;
    }

    public double calculateHalfYearAverage(int half) {
        if (dailySteps == null) return 0.0;

        int startIndex, endIndex;
        if (half == 1) {
            startIndex = 0;
            endIndex = 180;
        } else {
            startIndex = 181;
            endIndex = 364;
        }

        int halfTotal = 0;
        int days = endIndex - startIndex + 1;
        for (int i = startIndex; i <= endIndex; i++) {
            halfTotal += dailySteps[i];
        }
        return (double) halfTotal / days;
    }

    public String findMaxStepDay() {
        if (dailySteps == null) return "❌ Данные о шагах не считаны!";

        int maxSteps = dailySteps[0];
        int maxDayIndex = 0;

        for (int i = 1; i < 365; i++) {
            if (dailySteps[i] > maxSteps) {
                maxSteps = dailySteps[i];
                maxDayIndex = i;
            }
        }

        String date = getDateFromDayOfYear(maxDayIndex + 1);
        return String.format("✅ День с максимальным количеством шагов: %s, количество шагов: %d", date, maxSteps);
    }

    public String findMinStepDay() {
        if (dailySteps == null) return "❌ Данные о шагах не считаны!";

        int minSteps = dailySteps[0];
        int minDayIndex = 0;

        for (int i = 1; i < 365; i++) {
            if (dailySteps[i] < minSteps) {
                minSteps = dailySteps[i];
                minDayIndex = i;
            }
        }

        String date = getDateFromDayOfYear(minDayIndex + 1);
        return String.format("✅ День с минимальным количеством шагов: %s, количество шагов: %d", date, minSteps);
    }

    public int countDaysExceedingN(int n) {
        if (dailySteps == null) return 0;

        int count = 0;
        for (int steps : dailySteps) {
            if (steps > n) {
                count++;
            }
        }
        return count;
    }

    public boolean writeAnnualAverageToMeanTxt(double annualAvg) {
        File file = new File("mean.txt");
        double[] monthlyAverages = calculateMonthlyAverages();
        String[] monthNames = {"Январь", "Февраль", "Март", "Апрель", "Май", "Июнь", "Июль", "Август", "Сентябрь", "Октябрь", "Ноябрь", "Декабрь"};

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file))) {
            writer.write("===== Результаты подсчета шагов =====");
            writer.newLine();
            writer.write("📅 Среднее количество шагов за год: " + String.format("%.2f", annualAvg));
            writer.newLine();
            writer.newLine();
            writer.write("===== Среднее количество шагов за каждый месяц =====");
            writer.newLine();
            for (int i = 0; i < 12; i++) {
                writer.write(monthNames[i] + "：" + String.format("%.2f", monthlyAverages[i]));
                writer.newLine();
            }
            return true;
        } catch (IOException e) {
            System.err.println("❌ Ошибка при записи в файл mean.txt: " + e.getMessage());
            return false;
        }
    }

    private String getDateFromDayOfYear(int dayOfYear) {
        int month = 0;
        int day = dayOfYear;

        while (month < 12 && day > MONTH_DAYS[month]) {
            day -= MONTH_DAYS[month];
            month++;
        }

        return String.format("%d/%d", month + 1, day);
    }
}
