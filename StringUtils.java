public class StringUtils {
    public static String commonChars(String s1, String s2) {
        StringBuilder result = new StringBuilder();
        for (char c : s1.toCharArray()) {
            if (s2.indexOf(c) >= 0 && result.indexOf(String.valueOf(c)) == -1) {
                result.append(c);
            }
        }
        return result.toString();
    }
}