import java.util.Arrays;

public class Array {
    static void reverseArray(int[] arr) {
        int j = arr.length - 1;
        for (int i = 0; i < j; i++) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            j--;
        }
    }

    public static void main(String[] args) {
        int[] arr = {12, 23, 45, 46};
        reverseArray(arr);
        System.out.println(Arrays.toString(arr));
    }
}
