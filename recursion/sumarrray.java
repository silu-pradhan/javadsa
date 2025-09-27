package recursion;

import java.util.Scanner;

public class sumarrray {
    public static void main(String[] args) {
        Scanner sc=new Scanner (System.in);
        int a[]={1,3,6};
        int n=a.length;
        System.out.println(SumArray(a,n,0));
    }
    static int SumArray(int a[],int n,int idx){
        if(idx==n){
            return 0;
        }
        int sumans=SumArray(a,n,idx+1);
        return sumans+a[idx];
    }


    }

