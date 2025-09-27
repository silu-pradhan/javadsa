package bitmanipulation;

public class evenodd {
    public static void main(String[] args) {
        oddoreven(15);


    }
    public static void oddoreven(int n){
        int bitmask=1;
        if((n&bitmask)==0){
            System.out.println("even");
        }
        else{
            System.out.println("odd");
        }
    }
}
