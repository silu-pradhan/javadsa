import java.util.Scanner;

public class basic_06_percentage {
    public static void main(String[]args){
        Scanner silu=new Scanner(System.in);
        System.out.print("enter the physics mark");

        int physics=silu.nextInt();
        System.out .print("enter the math mark");
        int math=silu.nextInt();
        System.out.print("enter the chemstry mark");
        int chemstry=silu.nextInt();
        System.out.print("enter the mechanics mark");
        int mechanics=silu.nextInt();
         float percentage=((physics+math+chemstry+mechanics)/400.0f)*100;
        System.out.print(percentage);

    }
}