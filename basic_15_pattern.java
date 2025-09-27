import java.util.Scanner;

public class basic_15_pattern {
    public static void main(String[] args) {
        Scanner silu=new Scanner(System.in);
        System.out.println("enter a number");
        int num=silu.nextInt();
        for(int i=1;i<=5;i++){
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            System.out.print("\n");

        }

    }



}
