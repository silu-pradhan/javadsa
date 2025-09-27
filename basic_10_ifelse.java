import java.sql.SQLOutput;
import java.util.Scanner;

public class basic_10_ifelse {
    public static void main(String[]args){

        Scanner silu=new Scanner(System.in);
        System.out.println("enter first number");
        int num1=silu.nextInt();
        System.out.println("enter  second number");
        int num2=silu.nextInt();
        System.out.println("enter third  number");
        int num3=silu.nextInt();
        if(num1>num2&&num1>num3){
            System.out.printf("%d",num1);

        }
        if(num2>num3&&num2>num1){
            System.out.println("num2 is greater");
        }


        if(num3>num1&&num3>num2){
            System.out.println("num3 is greater");
        }


    }
}
