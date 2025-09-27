package arraylist;
import java.util.ArrayList;
public class containmaxwater {
    public static void main(String[] args) {
        ArrayList<Integer> height=new ArrayList<>();
       height.add(1);
       height.add(8);
        height.add(6);
        height.add(2);
        height.add(5);
        height.add(4);
        height.add(8);
        height.add(3);
        height.add(7);
        System.out.println(containwater(height));
    }
    public static int containwater(ArrayList<Integer>height){
        int lp=0;
        int rp=height.size()-1;
        int maxwater=0;
        while(lp<rp){
            int hp=Math.min(height.get(lp),height.get(rp));
            int width=rp-lp;
            int water=hp*width;
            maxwater=Math.max(water,maxwater);
            if(height.get(lp)<height.get(rp)){
                lp++;
            }
            else{
                rp--;
            }
        }
        return maxwater;
    }
}
