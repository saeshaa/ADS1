public class Task7 {
    public static void reversePrint(int[] arr, int i) {
        if (i == arr.length) return;
        reversePrint(arr, i + 1);
        System.out.print(arr[i] + " ");
    }

    public static void main(String[] args) {
        int[] arr = {1, 4, 6, 2};
        reversePrint(arr, 0);
    }
}
