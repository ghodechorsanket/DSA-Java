public class CountOccurrence {

    static int countOccurrence(int[] arr, int target) {

        int first = FirstOccurrence.firstOccurrence(arr, target);

        if (first == -1) {
            return 0;
        }

        int last = LastOccurrance.lastOccurrence(arr, target);  

        return last - first + 1;
    }

    public static void main(String[] args) {

        int[] arr = {1, 2, 3, 3, 3, 3, 5, 7};
        int target = 3;

        System.out.println(countOccurrence(arr, target));
    }
}