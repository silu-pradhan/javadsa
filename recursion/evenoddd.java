package recursion;
import java .util.Scanner;
public class evenoddd {
    public static void main(String[] args) {
        System.out.println("enter the number ");
        Scanner sc=new Scanner (System.in);
        int n=sc.nextInt();
        System.out.println(even(n));

    }
    static int even(int n){
        return count(n,0);
    }
    static int count (int n,int c){
        if(n==0){
            return c;
        }
        if(n%2==0){
            return count(n/2,c+1);
        }
        return count (n-1,c+1);
    }
}
