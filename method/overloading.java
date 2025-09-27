package method;
import java.util.*;
public class overloading {
    public static void main(String[]args){
        int a=10;
        int b=15;
        int c=30;
        System.out.println(sum(a,b));
        System.out.println(sum(a,b,c));
    }
    public static int sum(int a,int b){
        int add=a+b;
        return add;
    }
    public static int sum(int a,int b,int c){
        int add=a+b+c;
        return add;
    }

}
