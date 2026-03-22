public class Task2 {
    public static int sum(int[] arr, int i) {
        if (i == arr.length) return 0;
        return arr[i] + sum(arr, i + 1);
    }

    public static void main(String[] args) {
        int[] arr = {3, 2, 4, 1};
        double avg = (double) sum(arr, 0) / arr.length;
        System.out.println(avg);
    }
}