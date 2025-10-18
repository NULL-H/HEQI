import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Random;

public class StepFileGenerator {
    public static void main(String[] args) {
        generateStepsFile();
    }

    private static void generateStepsFile() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("steps.txt"))) {
            Random random = new Random();
            for (int day = 1; day <= 365; day++) {
                int steps = random.nextInt(10000);
                writer.write(String.valueOf(steps));
                writer.newLine();
            }
            System.out.println("✅ Файл steps.txt успешно создан (данные о шагах за 365 дней)");
        } catch (IOException e) {
            System.err.println("❌ Ошибка при создании файла steps.txt: " + e.getMessage());
        }
    }
}