package stack;

import java.util.ArrayList;
import java.util.Stack;

public class stackusingArraylist {


    static ArrayList<Integer>list=new ArrayList<>();
    public static boolean isEmpty(){
        return list.size()==0;
    }
    public static void  push(int data){
//        push ioperation
        list.add(data);
    }
    public static int pop (int data){
//        pop operation
        int top=list.get(list.size()-1);
        list.remove(list.size()-1);
        return top;

    }
//    peek
    public static int peek(){
        //peek opearation
        return list.get(list.size()-1);
    }

    public static void main(String[] args) {
        Stack s=new Stack<>();
        s.push(2);
        s.push(3);
        s.push(4);
        s.push(9);
        System.out.println(s.peek());
        while(!s.isEmpty()){
            System.out.println(s.pop());
        }

    }
}
