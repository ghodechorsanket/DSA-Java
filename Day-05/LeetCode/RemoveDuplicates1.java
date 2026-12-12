import java.util.Arrays;

public class RemoveDuplicates1 {
    static int removeDuplicates(int[] arr) {
        int slow = 1;
        int fast = 1;
        if ( arr.length == 0){
            return 0;
        }
        
        while ( fast < arr.length){
            if (arr[fast]!= arr[slow -1 ] ){
                arr[slow] = arr[fast];
                slow ++;
            }
            fast ++;
        }

        return slow ;

    }
    public static void main(String[] args) {
        int [] arr={1,1,2,2,3,3,4} ; 

       int k = removeDuplicates(arr);

        System.out.println(k);
        System.out.println(Arrays.toString(arr));   
    }
}