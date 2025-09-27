package pattern;

public class hallowtriangle {
//    nis row m is col
    public static void hallow_triangle(int n,int m){
        String ch="a";
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                if(i==1||i==n||j==1||j==m){
                    System.out.print(ch);

                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();

        }
    }
    public static void main(String args[]){
        hallow_triangle(4,5);
    }
}
