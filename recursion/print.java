package recursion;
import java.util.Scanner;
public class print {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
       int[]a={1,2,3,4,5};
       int n=a.length;
       Print(a,n,0);
    }
    static void Print (int a[],int n,int idx){
        if(idx==n){
            return ;
        }

        Print(a,n,idx+1);
        System.out.print(a[idx]);
    }
}
