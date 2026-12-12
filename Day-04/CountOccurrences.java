
public class CountOccurrences {
    static int countBruteForce(int[] arr, int target) {
        int countB = 0;

        for( int i = 0 ; i < arr.length ; i ++){
            if(arr[i] == target){
                countB ++;
            }
        }

        return countB;
    }

    static int countUsingOccurrences(int[] arr, int target) {

        int first = FirstOccurrence.firstOccurrence(arr, target);

        int last = LastOccurrence.lastOccurrence(arr, target);

        int countO = 0;

        if (first != -1 && last != -1){
            countO = last - first + 1;
        }

        return countO;
     }

    static int countUsingBounds(int[] arr, int target) {
        int lb = LowerBound.lowerBound(arr, target);

        int ub = UpperBound.upperBound(arr, target);
        
        int countLU = ub - lb ;

        return countLU;
    }   

    public static void main(String[] args) {
        int [] arr = {2,3,3,3,3,5,7,9};
        int target  = 4 ;

        System.out.println(countBruteForce(arr, target));
        System.out.println(countUsingOccurrences(arr, target));
        System.out.println(countUsingBounds(arr, target));
    }
}
