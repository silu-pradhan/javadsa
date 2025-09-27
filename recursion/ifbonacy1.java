package recursion;

import com.sun.security.jgss.GSSUtil;

public class ifbonacy1 {
    public static void main(String[] args) {
        int n=7;
        int first=0;
        int last=1;
        series(first,last,n-2);

    }
    static void series(int first,int last,int n){
        if(n==0){
            return;
        }
        int c=first+last;
        System.out.print(c);
        series(last,c,n-1);
        System.out.println(c);

    }
}
