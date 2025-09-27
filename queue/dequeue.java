package queue;

import java.util.LinkedList;
import java.util.Stack;
import java.util.*;
public class dequeue {
Deque<Integer>qq=new LinkedList<>();


    public  void push( int data){
        qq.addLast(data);
        System.out.println(qq);

    }
    public  int pop(){
       return  qq.removeLast();

    }
    public  void peek(){
qq.peekFirst();

    }


    public static void main(String[] args) {
        Stack<Integer>s=new Stack<>();
        s.push(1);
        s.push(2);
        s.push(3);
        s.push(3);
        System.out.println(s.peek());
        while(!s.isEmpty()){
            System.out.println(s.pop());

        }

    }
}
