import java.util.*;

public class Task07_ReverseString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите строку: ");
        String s = sc.nextLine();
        StringBuilder sb = new StringBuilder(s);
        System.out.println("Разворот: " + sb.reverse().toString());
    }
}
