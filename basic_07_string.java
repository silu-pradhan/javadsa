import java.sql.SQLOutput;

public class basic_07_string {
    public static void main(String[]args){
     int arr[]=new int [20];
     arr[0]=5;
     arr[1]=6;
     arr[2]=8;
     arr[3]=1;
     int n=4;
   int capacity=20;
     int ke=46;
        System.out.print("before insort the element");
     for(int i=0;i<n;i++)
         System.out.print(arr[i] + " ");

        System.out.print("after the insort the element");
       int  m= insorted(arr,ke,capacity,n);
       for(int i=0;i<m;i++)

           System.out.print(arr[i]+" ");



    }



    static int insorted(int arr[],int n,int ke,int capacity){
        if(n>=capacity)
            return n;
            arr[n]=ke;
            return (n+1);


    }
}



