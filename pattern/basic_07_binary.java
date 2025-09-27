package pattern;

import java.util.Scanner;

public class basic_07_binary {
    public static void main(String[] args) {


        Scanner sc =new Scanner(System.in);
        System.out.println("enter a number");
        int n=sc.nextInt();
        int  sum;
        for(int i=1;i<=n;i++){
            for(int j=1;j<=i;j++){
                sum=i+j;
                if(sum%2==0){
                    System.out.print(" 1");
                }
                else{
                    System.out.print(" 0");
                }
            }
             for(int j=n-1;j>=1;j--){
                 System.out.print(" ");
             }
            System.out.println();
        }

    }
}
