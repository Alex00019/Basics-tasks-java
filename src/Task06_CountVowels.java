import java.util.*;

public class Task06_CountVowels {
    private static final String RUS_VOWELS = "аеёиоуыэюяАЕЁИОУЫЭЮЯ";
    private static final String ENG_VOWELS = "aeiouAEIOU";

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Введите строку: ");
        String s = sc.nextLine();
        int count = 0;
        for (char ch : s.toCharArray()) {
            if (RUS_VOWELS.indexOf(ch) >= 0 || ENG_VOWELS.indexOf(ch) >= 0) {
                count++;
            }
        }
        System.out.println("Количество гласных: " + count);
    }
}
