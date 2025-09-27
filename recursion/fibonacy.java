package recursion;

public class fibonacy {
    public static void main(String[] args) {
        int n=7;
        int firstnumber=0;
        int secondnumber=1;
       series(firstnumber,secondnumber,n);

    }
   public static void series(int first,int second,int n){
        int i=0;
        int c;

        while( i<=n){


                 c=first+second;
                first=second;
                second=c;
            System.out.println(c);
            i++;
        }



    }
}
