package recursion;
import java.util.Scanner;
public class muitiplication {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        System.out.println("enter the number");
        int k=sc.nextInt();
        System.out.println("enter the size of the of the number");
        int s=sc.nextInt();
        mult(k,s);
    }
   static void mult(int k,int s){
//        base condition
       if(s==0){
           return;
       }
//       mult(k,s-1);
//       System.out.println(k*s);
       System.out.println(k*s);
       mult(k,s-1);


    }
}
