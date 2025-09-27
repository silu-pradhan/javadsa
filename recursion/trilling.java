package recursion;

public class trilling {

    public static int trill(int n){
//        base case
        if( n==0 || n==1){
            return 1;
        }
//        vertical
        int vertical=trill(n-1);
        int horizantal=trill(n-2);
        int total=vertical+horizantal;
        return total;
    }
    public static void main(String[] args) {
        System.out.println(trill(3));

    }
}
