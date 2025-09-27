import java.util.*;

public class Task01_MinOfTwo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Введите первое число: ");
            double a = Double.parseDouble(sc.nextLine().trim());
            System.out.print("Введите второе число: ");
            double b = Double.parseDouble(sc.nextLine().trim());
            double m = (a < b) ? a : b;
            System.out.println("Минимум: " + m);
        } catch (Exception e) {
            System.out.println("Ошибка ввода: " + e.getMessage());
        }
    }
}
