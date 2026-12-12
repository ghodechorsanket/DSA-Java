public class RotatedArray {
    static int searchInRotatedArray(int[] arr , int target){
        int left = 0;
        int right = arr.length - 1;
        int result = -1 ;

        while(left <= right){
            int mid = left + (right -left)/ 2;
            if ( arr[mid] == target){
                return mid;
            }else if (arr[left] <= arr[mid] ){

                if (arr[left] <= target && target < arr[mid]){
                    right = mid - 1;
                }else {
                    left = mid + 1;
                }

            }else{

                if ( arr[mid] <  target && target <= arr[right]){
                    left = mid  + 1;
                }else {
                    right = mid -1 ;
                }
            }
        }

        return result ;
    }

    public static void main(String[] args) {
        int [] arr = {4,5,6,7,0,1,2};
        int target = 4 ;

        System.out.println(searchInRotatedArray(arr, target));
    }
}
