package recursion;

import java.util.Scanner;

public class increasing {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number");
        int n=sc.nextInt();
        printInc(n);
    }
    public static void printInc(int n){
        if(n==1){
            System.out.println(n);
            return;

        }
        printInc(n-1);
        System.out.println(n+"");
    }
}
