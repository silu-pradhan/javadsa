package recursion;

public class binarysearch {
    public static void main(String[] args) {
        int []arr={1,2,3,4,5,6,};
        int stat=0;
        int end=arr.length-1;
        int target=1;
        System.out.println(bs(arr,target,0,arr.length-1));
    }
    static int bs(int arr[],int target,int s,int l){
        if(s>l){
            return-1;

        }
        int mid=s+(l-s)/2;
        if(arr[mid]==target){
            return mid;
        }
        if(target<arr[mid]){
            return bs(arr,target,s,l-1);
        }
        return bs(arr,target,s+1,l);
    }
}
