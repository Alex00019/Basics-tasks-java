import java.util.*;

public class Task10_FindInArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Введите массив чисел (через пробел/запятую): ");
            String line = sc.nextLine();
            java.util.List<Double> nums = Utils.parseNumbers(line);
            System.out.print("Введите число X: ");
            String xRaw = sc.nextLine().trim().replace(',', '.');
            double x = Double.parseDouble(xRaw);
            boolean found = Utils.containsWithTolerance(nums, x, 1e-9);
            System.out.println(found ? "Найдено" : "Не найдено");
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
