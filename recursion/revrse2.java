package recursion;

public class revrse2 {

        public static void main(String[] args) {
            int n=1234;
            int ans=rev(n);
            System.out.println(ans);

        }
        static int  rev(int r){
            int sum=0;
            if(r==0){
                return 0;
            }
            int rem=r%10;
            sum=sum*10+rem;
            return rev(r/10);
        }
}
