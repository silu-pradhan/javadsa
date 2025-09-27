package bitmanipulation;

public class getithbit {
    public static void main(String[] args) {
        System.out.print(setIthbit(12,2));
    }
    public static int setIthbit(int n,int i){
        int bitmask=1<<i;
        return n|bitmask;




    }
}
