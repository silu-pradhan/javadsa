package arraylist;
import java.util.ArrayList;
import java.util.*;
public class first {
    public static void main(String[] args) {
     ArrayList<Integer>list=new ArrayList<>();
     list.add(1);
     list.add(2);
     list.add(3);
     list.add(4);
        System.out.println(list);
//        System.out.println(list.get(1));
//        System.out.println(list.get(3));b
//        list.remove(2);
//   list.set(0 ,4);
//        System.out.println(list);
//        list.set(1,3);
//        System.out.println(list);
//        System.out.println(list.contains(4));
//        System.out.println(list.contains(12));
//       reverse of the arraylist
//        for(int i=list.size()-1;i>=0;i--){
//            System.out.println(list.get(i));
//        }
//        find maximum of the array
//       int max=Integer.MIN_VALUE;
//       for(int i=0;i<list.size();i++){
////           if(max<list.get(i)){
////               max=list.get(i);
////           }
////           max=Math.max(max,list.get(i));
//       }
//        System.out.println(max);
//        swap number
        int idx1=1;
        int idx2=2;
        swapnum(list,idx1,idx2);
        System.out.println(list);
    }
    public static void swapnum(ArrayList<Integer>list,int idx1,int idx2){
        int temp=list.get(idx1);
        list.set(idx1,list.get(idx2));
        list.set(idx2,temp);

    }
}
