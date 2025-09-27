package string;

public class pallindrome {
    public static void main(String[] args) {
        String str="santanu";
        System.out.println(isPallindrome(str));
    }
    public static boolean isPallindrome(String str){
        for(int i=0;i<str.length()/2;i++){
            int n=str.length();
            if(str.charAt(i)!=str.charAt(n-1-i)){
                return false;
            }
//            not a pallindrome
        }
        return true;
    }
}
