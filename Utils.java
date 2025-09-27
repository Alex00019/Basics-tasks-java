import java.util.*;
import java.math.BigDecimal;

public class Utils {
    /** Парсит строку чисел, разделённых пробелами или запятыми, в список Double. */
    public static List<Double> parseNumbers(String s) {
        if (s == null) return Collections.emptyList();
        String norm = s.replace(',', ' ');
        String[] parts = norm.trim().split("\\s+");
        List<Double> out = new ArrayList<>();
        for (String p : parts) {
            if (p.isBlank()) continue;
            try {
                out.add(Double.parseDouble(p));
            } catch (NumberFormatException e) {
                // игнорируем нечисловые токены
            }
        }
        return out;
    }

    /** Проверяет, содержится ли x (по значению) среди чисел nums с допуском eps */
    public static boolean containsWithTolerance(List<Double> nums, double x, double eps) {
        for (double v : nums) {
            if (Math.abs(v - x) <= eps) return true;
        }
        return false;
    }
}
