package oops;

public class inheristance {
  static   class a{
        int a,b,c;
        void add(){
            a=10;
            b=5;
            c=a+b;
            System.out.println("add of the two number is "+ c);
        }
        void sub(){
            a=130;
            b=34;
            c=a-b;
            System.out.println("subtract of the two number is"+ c);
        }
    }
  static  class b extends a{
        void mul(){
            a=20;
            b=5;
            c=a*b;
            System.out.println("multiplication of the two parameter is"+c);
        }
        void div(){
           a=40;
           b=5;
            System.out.println("divisionof the two number is"+ c);
        }
    }
     static class c extends b{
        void print(){
            System.out.println("this is a basic calculater");
        }
    }



      public static void main(String[] args) {
          c r = new c();
          r.add();
          r.sub();
          r.mul();
          r.div();
          r.print();
      }
  }

