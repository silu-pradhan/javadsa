package oops;

import method.employe;

public class first {
   public static class employe{
        int id=4;
      String name="bnasasnti";

    }
    public static void fun(employe silu){
silu.id=9;
return;
    }
    public static void main(String[] args) {
        System.out.println("this my first our first custom class");
    employe silu =new employe();
        System.out.println(silu.id);
        silu.id=7;
        silu.name="sadhu";
        System.out.println(silu.name);
        System.out.println( silu.id);
        fun(silu);
        System.out.println(silu.id);
    }
}
