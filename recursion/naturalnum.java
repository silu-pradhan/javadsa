package recursion;


import java.util.Scanner;

public class naturalnum {
    public static void main(String[] args) {
        System.out.println("enter the number of input");
        Scanner sc=new Scanner (System.in);
        int num=sc.nextInt();
        System.out.println(num);
    }
    static int natural(int n){
        if(n==0){
            return 0;

        }
        if(n%2==0){
            return natural(n-1)-n;
        }
        return natural(n-1)+n;
    }
}
