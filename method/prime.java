package method;

public class prime {
    public static void main(String[] args) {

        primeinrange(200);
    }
    public static boolean isPrime(int a){
        for(int i=2;i<a-1;i++){
            if(a%1==0){
              return false;

            }
        }
        return true;
    }
    public static void primeinrange (int b){
        for(int i=2;i<b;i++){
            if(isPrime(i)) {
                System.out.println(i + " ");
            }
        }
        System.out.println();
    }
}
