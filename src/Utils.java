import java.util.*;

public class Utils {
    /** Парсит строку чисел, разделённых пробелами или запятыми, в список Double. */
    public static java.util.List<Double> parseNumbers(String s) {
        if (s == null) return java.util.Collections.emptyList();
        String norm = s.replace(',', ' ');
        String[] parts = norm.trim().split("\\s+");
        java.util.List<Double> out = new java.util.ArrayList<>();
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
    public static boolean containsWithTolerance(java.util.List<Double> nums, double x, double eps) {
        for (double v : nums) {
            if (Math.abs(v - x) <= eps) return true;
        }
        return false;
    }
}
