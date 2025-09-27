package recursion;

public class sumdigit {
    public static void main(String[] args) {
        int ans=sum(6);
        System.out.println(ans);
    }
    static int sum(int n){
        if(n<=1){
            return 1;
        }
        return(n%10*n/10);
    }
}
