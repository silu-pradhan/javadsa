package game;
import java.util.Random;
import java .util.Scanner ;
public class rock_paper_scissor {
    public static void main(String[] args) {
        //0 for rock\ili
        //1 for paper
        //2 for scissor
        Scanner sc=new Scanner (System.in);
        System.out.println("enter 0 for rock,enter 1 for pqper,enter 2 for scissor");
        int  userinput=sc.nextInt();
        Random random=new Random();
        int computerinput= random.nextInt( 3);
        if(computerinput==0){
            System.out.println("rock");
        }
        else if(computerinput==1){
            System.out.println("paper");
        }
        else if(computerinput==2){
            System.out.println("scissor");
        }
        if(userinput==computerinput){
            System.out.println("draw");
        }
        else if((userinput==0&&computerinput==2)||(userinput==1&&computerinput==0)||(userinput==2&&computerinput==1)){
            System.out.println("you win");
        }
        else{
            System.out.println("you lose");
        }
    }


}
