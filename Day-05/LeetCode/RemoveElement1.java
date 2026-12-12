public class RemoveElement1 {
    static int removeElement(int[] arr, int val) {

        int slow = 0;
        int fast = 0;

        while (fast < arr.length) {
            if (arr[fast] != val){
                arr[slow] = arr[fast];

                slow ++;
            }
            fast ++;
        }
        return slow;

    }
    public static void main(String[] args) {
        int [] arr = {3,2,2,3,4,3,5};
        int val = 3;

        System.out.println(removeElement(arr, val));
    }
}