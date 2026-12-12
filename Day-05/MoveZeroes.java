import java.util.Arrays;

public class MoveZeroes {
    static void moveZeroes(int[] arr) {
        int fast = 0 ;
        int slow = 0 ;

        while (fast < arr.length){

                if (arr[fast] != 0 ) {
                int temp = arr[slow];
                arr[slow] = arr[fast];
                arr[fast] = temp;

                slow ++;
               
            }
            fast ++;
        }
    
        
    }
    public static void main(String[] args) {
    int[] arr = {0, 1, 0, 3, 12 , 0, 0, 0 , 1};

    moveZeroes(arr);

    System.out.println(Arrays.toString(arr));
}
}