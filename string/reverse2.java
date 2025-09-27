package string;

public class reverse2 {
    public static void main(String[] args) {
        String str="santanu";
        rev(str);
    }
    public static void rev(String str){
        char[]ch=str.toCharArray();
//        convert to character array
        int n=ch.length;
        int s=0;
        int e=n-1;
        while(s<e){
//            swap
            char temp=ch[s]; 
            ch [s]=ch[e];
            ch [e]=temp;
            s++;
            e--;
        }
        for(char i=0;i<n;i++){
            System.out.print(ch[i]+"");
        }
    }
}
