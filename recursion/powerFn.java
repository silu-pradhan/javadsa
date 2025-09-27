package recursion;

public class powerFn {
    public static int power(int x,int n){
//        base case
        if(n==0){
            return 1;
        }
        int pow=power(x,n-1);
        int total=x*pow;
        return total;
    }

    public static void main(String[] args) {
        System.out.println(power(2,5));
    }
}
