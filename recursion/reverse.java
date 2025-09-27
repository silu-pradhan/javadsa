package recursion;

import java.util.Scanner;
public class reverse {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number of the element");
        int n=sc.nextInt();
        System.out.println(rev(n));

    }
    static int sum=0;
    static  int  rev(int n){

        if(n==0){
            return 0;
        }
        int rem=n%10;
        sum=sum*10+rem;
       return  rev(n/2);
    }
}
