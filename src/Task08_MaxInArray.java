import java.util.*;

public class Task08_MaxInArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Введите массив чисел (через пробел/запятую): ");
            String line = sc.nextLine();
            java.util.List<Double> nums = Utils.parseNumbers(line);
            if (nums.isEmpty()) {
                System.out.println("Ошибка: массив пуст или содержит нечисловые значения");
                return;
            }
            double max = nums.get(0);
            for (double v : nums) {
                if (v > max) max = v;
            }
            System.out.println("Максимум: " + max);
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
