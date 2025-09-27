package oops;

public class cellphone {
    public static class cell{
        public static void ring(){
            System.out.println("ringing....");
        }
        public static void vibrate(){
            System.out.println("vibrate..");
        }

    }
    public static void main(String[] args) {
     cell vivo=new cell();
     vivo.ring();
     vivo.vibrate();
    }
}
