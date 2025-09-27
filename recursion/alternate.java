package recursion;
import java.util.Scanner;
public class alternate {
    public static void main(String[] args) {
        System.out.println("enter the number of the element");
        Scanner sc=new Scanner (System.in);
        int n=sc.nextInt();
        System.out.println(alter(n));
    }
    static int alter(int n){
 return helper(n,0);
    }
    static int helper (int n,int steps){
        if(n==0){
            return steps;
        }
        if(n%1==0){
            return helper(n/2,steps+1);
        }
        return helper(n-1,steps+1);
    }
}
