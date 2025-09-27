package method;

public class sumandproduct {
    public static void main(String[] args) {
        int a=10;
        int b=15;
        System.out.println(sum(a,b));
        System.out.println(product(a,b));
    }
    public static int sum(int a,int b){
        int sum=a+b;
        return sum;
    }
    public static int product(int a,int b){
        int mult=a*b;
        return mult;

    }
}
