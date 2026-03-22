public class Task8 {
    public static boolean isDigits(String s, int i) {
        if (i == s.length()) return true;
        if (!Character.isDigit(s.charAt(i))) return false;
        return isDigits(s, i + 1);
    }

    public static void main(String[] args) {
        String s = "123456";
        System.out.println(isDigits(s, 0) ? "Yes" : "No");
    }
}
