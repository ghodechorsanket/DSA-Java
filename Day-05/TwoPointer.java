import java.util.*;
public class TwoPointer {
    static int[] twoSum(int[] arr, int target) {
        int left = 0;
        int right = arr.length -1;

        while ( left < right ){
            int sum = arr[left] + arr[right] ;

            if ( sum == target ){
               return new int[]{left, right};
            }else if( sum > target){
                right --;
            }else{
                left ++ ;
            }   
        }
        
        return new int[]{-1, -1};
    }

    public static void main(String[] args) {
        int [ ] arr ={ 1,2,3,4,6,8,10};

        int target = 10;

        System.out.println(Arrays.toString(twoSum(arr, target)));
    }
}
