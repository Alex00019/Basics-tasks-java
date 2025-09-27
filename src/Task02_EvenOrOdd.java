import java.util.*;

public class Task02_EvenOrOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            System.out.print("Введите целое число: ");
            long n = Long.parseLong(sc.nextLine().trim());
            System.out.println(n % 2 == 0 ? "Чётное" : "Нечётное");
        } catch (Exception e) {
            System.out.println("Ошибка ввода (нужно целое число): " + e.getMessage());
        }
    }
}
