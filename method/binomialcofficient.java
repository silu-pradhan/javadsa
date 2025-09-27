package method;

public class binomialcofficient {
    public static void main(String[] args) {
        binomial(5,3);

    }
    public static void binomial(int a,int b){
        int fact_n=fact(a);
        int fact_c=fact(b);
        int fact_ncr=fact(a-b);
        int ans=fact_n/(fact_c*fact_ncr);
        System.out.println("the answer is "+ans);
    }
    public static int  fact(int z){
        int f=1;
        for(int i=1;i<z;i++){
            f=f*i;
        }
        return f;
    }
}
