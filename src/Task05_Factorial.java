import java.util.*;
import java.math.BigInteger;

public class Task05_Factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Введите n (>=0): ");
            int n = Integer.parseInt(sc.nextLine().trim());
            if (n < 0) {
                System.out.println("Ошибка: n должно быть >= 0");
                return;
            }
            BigInteger res = BigInteger.ONE;
            for (int i = 2; i <= n; i++) {
                res = res.multiply(BigInteger.valueOf(i));
            }
            System.out.println("Факториал: " + res.toString());
        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
