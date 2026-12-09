public class SqrtX {
    
    static int sqrtX(int x){

        int left = 0;
        int right = x;
        int output = -1 ;

        while(left <= right){

            int mid = left + (right -left)/ 2;
            
            long square = (long) mid * mid ;
            if(square == x){
                return mid ;
            }else if(square < x ){
                output = mid ;
                left = mid + 1;
            }else {
                right = mid - 1;
            }
            
        }
       
        return output ;

    }

    public static void main(String[] args) {
        int x = 2147483647 ;

        System.out.println(sqrtX(x));
    }
}


