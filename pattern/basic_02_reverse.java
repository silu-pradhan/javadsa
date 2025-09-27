package pattern;

import java.util.Scanner;

public class basic_02_reverse {
    public static void main(String[] args) {
        Scanner silu=new Scanner(System.in);
        System.out.println("enter a number");

        int num=silu.nextInt();
        for(int i =num;0<=i;i--){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.print("\n");
        }
    }
}
