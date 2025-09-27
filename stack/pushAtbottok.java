package stack;

import java.util.Stack;

public class pushAtbottok {

    public static void pushAtbuttom(Stack<Integer>s,int data){
        if(s.isEmpty()){
            s.push(data);
            return;

        }
        int top=s.pop();
        pushAtbuttom(s,data);
        s.push(top);
    }

    public static void main(String[] args) {
        Stack s=new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);

        pushAtbuttom(s,4);

        while(!s.isEmpty()){
            System.out.println(s.pop());
        }

    }
}
