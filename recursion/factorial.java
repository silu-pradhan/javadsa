package recursion;
  import java.util.Scanner;
public class factorial {
    public static void main(String[] args) {
        System.out.println("enter the number ");


        Scanner sc=new Scanner (System.in);
        int n=sc.nextInt();
       int ans= factorial(n);
        System.out.println(ans);
    }
    public  static int factorial( int n){
        if(n==0){
            return 1;
        }
        factorial(n-1);
        int fact2=n*factorial(n-1);
        return fact2;
    }




}
