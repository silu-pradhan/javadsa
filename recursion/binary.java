package recursion;

public class binary {
    public static void main(String[] args) {
        int decimal_number=10;
        System.out.println(binary(decimal_number));
    }
    static int binary(int n){
        if(n==0){
            return 0;

        }
        else{
            return (n%2+10*binary(n/2));
        }
    }
}
