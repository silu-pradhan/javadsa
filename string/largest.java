package string;

public class largest {
    public static void main(String[] args) {
    int arr[]={2,5,8,9,3};

    int n=arr.length;

        System.out.println("largest element of the array"+largest(arr,n));
    }
    public static int largest(int arr[],int n){
        int larg=Integer.MIN_VALUE;

        int smal=Integer.MAX_VALUE;
        for(int i=0;i<arr.length;i++){
            if(larg<arr[i]){
                larg=arr[i];
            }
            if(smal>arr[i]){
               smal=arr[i];
            }
        }
        System.out.println("smallest element of the array is"+smal);
        return larg;
    }

}
