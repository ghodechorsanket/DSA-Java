public class LowerBound{
    static  int lowerBound(int[] arr, int target) {

        int left = 0;
        int right = arr.length - 1;
        int result = arr.length;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if ( arr[mid]  >= target ) {
                result = mid ;
                right = mid - 1;
            }else {
                left = mid + 1;
            }
        }
        return result ; 
    }

    public static void main(String[] args) {
        int [] arr = { 2,2,3,3,4,5,6,7,8};
        int target = 3 ;

        System.out.println(lowerBound(arr, target));
    }
}