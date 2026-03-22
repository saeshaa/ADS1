public class Task1 {
    public static void printDigits(int n) {
        if (n == 0) return;
        printDigits(n / 10);
        System.out.println(n % 10);
    }

    public static void main(String[] args) {
        int number = 5481;

        if (number == 0) {
            System.out.println(0);
        } else {
            printDigits(number);
        }
    }
}