package recursion;

public class firstoccurencer {


    public static int firstOccurence(int arr[],int key,int idx){
        if(idx==arr.length){
            return -1;

        }
        if(arr[idx]==key){
            return idx;
        }
        return firstOccurence(arr,key,idx+1);
    }
    public static void main(String[] args) {
        int arr[]={3,6,9,5,3,8,5};
        int key=5;
        System.out.println(firstOccurence(arr,key,0));
    }

}
