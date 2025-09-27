package recursion;

import java.util.Scanner;

public class decreasing {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the number");
        int n=sc.nextInt();
        printDec(n);
    }
    public static void printDec(int n){
        if(n==1){
            System.out.println(n);
            return;

        }
        System.out.println(n+"");
        printDec(n-1);
    }
}
