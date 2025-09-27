package recursion;



public class fibbonaci {
//    public static int sum(int n){
//        if(n==1){
//            return n;
//        }
//        int sum=n+sum(n-1);
//        return sum;
//    }
//    public static void main(String[] args) {
//        int n=5;
//        System.out.println( sum(5));
//
//    }
//  public static Boolean Issorted(int arr[],int i){
//      if(i==arr.length-1){
//          return true;
//
//      }
//      if(arr[i]>arr[i+1]){
//          return false;
//      }
//      else {
//          return true;
//      }
//  }
//
//    public static void main(String[] args) {
//        int arr[]={1,2,7,4,5};
//        int i=arr[0];
//        System.out.println(Issorted(arr,i));
//    }
    public static int firstoccurence(int arr[],int key,int st){
        if(st==arr.length){
            return -1;
        }
        if(arr[st]==key){
            return st;
        }
        return firstoccurence(arr,key,st+1);
    }
    public static void main(String args[]){
        int arr[]={1,3,4,8,9};
        int key=3;
        int st=arr[0];
        System.out.println( firstoccurence(arr,key,st));
    }
}
