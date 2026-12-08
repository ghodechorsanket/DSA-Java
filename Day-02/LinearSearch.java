public class LinearSearch {
    static int linearSearch(int[] arr, int target) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == target) {
                return i;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] arr = {12, 20, 30, 40, 50, 34};
        int target = 40;
        System.out.println(linearSearch(arr, target));
    }
}
