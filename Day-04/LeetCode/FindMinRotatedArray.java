public class FindMinRotatedArray {
    static int findMinInRotatedArray ( int [] arr){
        int left = 0;
        int right = arr.length -1 ;

        while( left < right){
            int mid = left + (right - left) / 2;

            if ( arr[mid] < arr[right]){
                right = mid ;

            }else {
                left = mid + 1;
            }
        }


        return arr[right];
    }

    public static void main(String[] args) {
        int [] arr= {4, 5, 6, 7,0 ,1, 2} ;
        
        System.out.println(findMinInRotatedArray(arr));
    
    
    }
}
