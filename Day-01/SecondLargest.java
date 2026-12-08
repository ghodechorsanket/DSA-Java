import java.util.Arrays;

public class SecondLargest {
    static void findSecondLargest(int[] arr) {
        if (arr.length < 2) {
            System.out.println("No second largest element");
            return;
        }
        int max = arr[0];
        int secMax = Integer.MIN_VALUE;
        boolean found = false;
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                secMax = max;
                max = arr[i];
                found = true;
            } else if (arr[i] < max && (!found || arr[i] > secMax)) {
                secMax = arr[i];
                found = true;
            }
        }
        if (found) {
            System.out.println(secMax);
        } else {
            System.out.println("No second largest element");
        }
    }

    public static void main(String[] args) {
        int[] arr = {0};
        findSecondLargest(arr);
        System.out.println(Arrays.toString(arr));
    }
}
