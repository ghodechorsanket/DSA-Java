import java.util.Arrays;

public class CopyEvenArray {
    static void copyEvenArray(int[] arr) {
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                count++;
            }
        }
        int[] newArr = new int[count];
        int i = 0;
        for (int j = 0; j < arr.length; j++) {
            if (arr[j] % 2 == 0) {
                newArr[i] = arr[j];
                i++;
            }
        }
        System.out.println(Arrays.toString(newArr));
    }

    public static void main(String[] args) {
        int[] arr = {12, 23, 45, 46, 12, 44, 45};
        copyEvenArray(arr);
        System.out.println(Arrays.toString(arr));
    }
}
