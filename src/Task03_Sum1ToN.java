import java.util.*;

public class Task03_Sum1ToN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Введите N (>=1): ");
            long n = Long.parseLong(sc.nextLine().trim());
            if (n < 1) {
                System.out.println("Ошибка: N должно быть >= 1");
                return;
            }
            long sum = n * (n + 1) / 2; // формула Гаусса
            System.out.println("Сумма от 1 до N: " + sum);
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
