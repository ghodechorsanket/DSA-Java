public class LowerBound {

    static int lowerBound(int[] arr, int target){

        int left = 0 ;
        int right = arr.length-1;
        int found = arr.length;
        while( left <= right){

            int mid = left + (right -left )/ 2;

            if( arr[mid] >= target ){
                found = mid;
                right = mid -1 ;
            }else { 
                left = mid + 1;
            }
        }

        return found ;
    }
    public static void main(String[] args) {
        
        int[] arr = {10, 20, 30, 40, 50};
        int target = 25;

        System.out.println(lowerBound(arr, target));
    }
    
}
