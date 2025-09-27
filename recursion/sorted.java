package recursion;

public class sorted {
    public static void main(String[] args) {
        int []arr={1,4,3,6,7,4};
        int n=arr.length;
        System.out.println(sort(arr,n,0));
    }
    static boolean sort(int arr[],int n,int idx){
        if(idx==n-1){
            return true;

        }
        return arr[idx]<arr[idx+1]&&sort(arr,n,idx+1);
    }
}
