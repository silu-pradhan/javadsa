package oops;

public class student {
    public static class stu{
        int rollno;
        String name;
    }
    public static void fun(stu x){

        System.out.println(x.name);
    }
    public static void main(String[] args) {
     stu silu=new stu();
     silu.name="priyanka";
     silu.rollno=15;
        System.out.println(silu.rollno);
        System.out.println(silu.name);
        fun(silu);
    }
}
