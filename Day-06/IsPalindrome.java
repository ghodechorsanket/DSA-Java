
public class IsPalindrome{
    public static boolean isPalindrome(String s){

        int left = 0;
        int right = s.length()-1;

        while(left < right){

            while(left < right && ! Character.isLetterOrDigit(s.charAt(left))){
                left ++;
            }
             while(left < right && ! Character.isLetterOrDigit(s.charAt(right))){
                right --;

            }
            if (Character.toLowerCase(s.charAt(right)) == Character.toLowerCase(s.charAt(left))){
                left ++ ;
                right --;

            }else{
                return false;
            }
        }
           return true;
        }
    public static void main(String[] args) {
        String s = "A man, a plan, a canal: Panama";

        System.out.println(isPalindrome(s));
    }
}