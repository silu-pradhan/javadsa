package recursion;

public class number {
    public static void main(String[] args) {
        int n=5;
        printnumber(n);

    }
    static void printnumber(int n){
        if(n==0){
            return;
        }
        System.out.println(n);
        printnumber(n-1);
    }
}
