import java.util.*;

public class Task09_SumArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Введите массив чисел (через пробел/запятую): ");
            String line = sc.nextLine();
            java.util.List<Double> nums = Utils.parseNumbers(line);
            double sum = 0.0;
            for (double v : nums) sum += v;
            System.out.println("Сумма элементов: " + sum);
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
