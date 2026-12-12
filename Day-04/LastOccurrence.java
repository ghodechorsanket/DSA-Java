public class LastOccurrence{
    static int lastOccurrence(int[] arr, int target) {
        int left = 0;
        int right = arr.length - 1;

        int result = -1;
        
        while(left <= right){
            int mid = left + (right - left)/2 ;

            if(arr[mid] == target){
                result = mid;
                left = mid + 1;
            }else if (  arr[mid] > target ){
                right = mid  - 1 ;
            }else {
                left = mid + 1;
            }
        }

       
        return result ;
    }

    public static void main(String[] args) {
        int [] arr = {2,3,3,3,3,5,7,9};
        int target = 3;

        System.out.println(lastOccurrence(arr, target));
    }
}