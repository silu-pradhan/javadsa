package pattern;

public class allpatern {
//   for(int j=1;j<=(2*i)-1;j++){
//                System.out.print("*");
//            }  public static void diamond(int n){
////        1st half
//                for(int i=1;i<=n;i++){
////            inner loop
////            space
//                    for(int j=1;j<=(n-i);j++){
//                        System.out.print(" ");
//                    }
////            star
//
//                    System.out.println();
//        }
////       2nd half
//  for(int i=n;i>=1;i--){
////      inner loop
////      space
//      for(int j=1;j<=n-i;j++){
//          System.out.print(" ");
//
//      }
//      for(int j=1;j<=(2*i)-1;j++){
//          System.out.print("*");
//      }
//      System.out.println();
//  }
 public static void Hallow_rhombus(int n){
//     outer lop
     for(int i=1;i<=n;i++){
//         space

         for(int j=1;j<=n-i;j++){
             System.out.print(" ");
         }
//         boundaty line
         for(int j=1;j<=n;j++){
             if(i==1||i==n||j==1||j==n){
                 System.out.print("*");
             }
             else{
                 System.out.print(" ");
             }
         }
         System.out.println();
     }


        }


    public static void main(String args[]){
//        diamond(5);
        Hallow_rhombus(5);

    }

}
