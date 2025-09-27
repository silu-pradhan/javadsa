package stack;

import java.util.Stack;
import java.util.*;
public class stringUsingArray {

    public static StringBuilder reverseString(String str) {
//        push operation in stack using string
        Stack s = new Stack<>();
        int idx=0;
        while(idx<str.length()){
            s.push(str.charAt(idx));
            idx++;
        }
//        track the order and reverse the string
        StringBuilder result=new StringBuilder();
          while(!s.isEmpty()){
              char curr= (char) s.pop();
              result.append(curr);


          }
return result;

    }
        public static void main (String[]args){
       String str="abcde1";
            System.out.println(reverseString(str));

        }

//    public static void main (String[] args) {
//        String str="abcde";
//        int result=reverseString(str);
//        System.out.println(result);
//    }

}
