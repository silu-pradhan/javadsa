package loop;

public class insert {
    public static void main(String[] args) {
        int a[]=new int[20];
        a[0]=1;
        a[1]=5;
        a[2]=6;
        a[3]=9;
        int n=4;
        int capacity=20;
        int key=20;
        System.out.println("before insert of the array");
        for(int i=0;i<n;i++){
            System.out.println(a[i]+ "");
        }
        System.out.println("after insert the array");
       Insert(a,n,capacity,key);
        System.out.println("after insrt the array");
        for(int i=0;i<n;i++){
            System.out.println(a[i]+ "");
        } 
    }
    static int Insert(int a[],int n,int k,int t){
        if(n>=k){
            return n;
        }
        a[n]=k;
        return n+1;
    }
}
