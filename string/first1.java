package string;

public class first1 {
    public static void main(String[] args) {
        String str="santanu pradhan";
        int indexsize=str.length();
        System.out.println(indexsize);
        int firstindex=str.indexOf('n');
//        stating index of the string
        System.out.println(firstindex);
        int lastindex=str.lastIndexOf('n');
        System.out.println(lastindex);
        int _char=str.charAt(4);
        System.out.println(_char);

    }
}
