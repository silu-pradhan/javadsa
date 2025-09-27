package loop;
//import java.util.Scanner;
public class gcd {
    public static void main(String[] args) {
//        Scanner sc=new Scanner (System.in);
//        System.out.println("enter the divisor");
        int x=15;
//        System.out.println("enter the divident");
        int y=18;
        System.out.println(GreatDiv(x,y));;
    }
    static int GreatDiv(int x,int y){
        if(x%y==0){
            return y;
        }
        return GreatDiv(y,x%y);
    }
}
