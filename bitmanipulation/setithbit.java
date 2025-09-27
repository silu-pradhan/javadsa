package bitmanipulation;

public class setithbit {
    public static void main(String[] args) {
        System.out.println(setith(12,3));
    }
    public static int setith(int n,int i){
        int bitmask=~(1<<i);
        return n&bitmask;
    }
}
