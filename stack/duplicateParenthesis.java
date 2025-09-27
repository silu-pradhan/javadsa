package stack;

import java.util.Stack;

public class duplicateParenthesis {
    public static boolean duplicate(String str){
        Stack s=new Stack<>();
        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);
            if(ch==')'){
                int count=0;
                int front= (int) s.peek();
                while(front != '(' ){
                    s.pop();
                    count++;
                }
                if(count<1){
                    return true;//duplicate statement
                }else{
                    s.pop();
                }
            }else{
                s.push(ch);
            }
        }

        return true;
    }


    public static void main(String args[]) {
        String str="((a+b)+(c+d))";
        System.out.println(duplicate(str));
    }
}
