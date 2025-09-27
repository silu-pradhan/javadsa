package method;

public class callbyvalue {
    public static void main(String[] args) {
        int no=10;
        update(no);

        System.out.println(no);
    }
//    java always follows call by refernce
    

    public static void update(int n){
        int no=20;

    }
}
