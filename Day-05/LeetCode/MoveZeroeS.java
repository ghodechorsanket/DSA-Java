import java.util.*;
public class MoveZeroeS {
    public static  void moveZeroes(int[] nums) {
        int fast = 0;
        int slow = 0;

        while (fast < nums.length){
            if (nums[fast] != 0){
                int temp = nums[slow];
                nums[slow] = nums[fast];
                nums[fast]= temp;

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