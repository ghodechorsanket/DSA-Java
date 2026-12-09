
public class FirstOccurrence {
    
    static int firstOccurrence(int[] arr, int target){

        int left = 0;
        int right = arr.length-1;
        int found  =  -1;

        while(left <= right){

            int mid = left + (right -left)/ 2;
            
            if(arr[mid] == target){
                found = mid;
                right = mid - 1;

            }else if(arr[mid] < target ){
                left = mid + 1;
            }else {
                right = mid - 1;
            }
            
        }
       
        return found ; 

    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 3, 3, 3, 5, 7};
        int target = 3;

        System.out.print( firstOccurrence(arr, target));
    }
}

