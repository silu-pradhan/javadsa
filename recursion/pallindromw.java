package recursion;

import java.util.Scanner;
public class pallindromw {
    public static void main(String[] args) {
        System.out.println("enter the input number");
   Scanner sc=new Scanner (System.in);
   int n=sc.nextInt();
        System.out.println(count(n));
 }
 static int count (int n){
      return helper(n,0);
 }
 static int helper(int n,int c){
        if(n==0){
            return c;
        }
        int rem=n%10;
        if(rem==0){
            return helper(n/10,c+1);
        }
        return helper(n/10,c);
 }
}
