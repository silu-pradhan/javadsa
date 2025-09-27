package loop;

import java.util.Scanner;

public class firstloop {

    public static void main(String[]args){
        Scanner silu=new Scanner(System.in);
        System.out.println("enter a number");
        int a= silu.nextInt();
        for(int i=0;i<a;i++){
            System.out.print(2*i);
        }
    }
}
