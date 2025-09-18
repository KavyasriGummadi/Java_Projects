import java.util.Scanner;
import java.util.Random;
public class rock {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("select one among \n 0.rock \n 1.paper \n 2.scissor  :");
        int userinput=sc.nextInt();

        Random random=new Random();
        int computerInput= random.nextInt(3);
        System.out.println(" Your Number :" +userinput);
        System.out.println( " Computer number :"+computerInput);

        if(userinput==computerInput){
            System.out.println(" Draw");
        }
        else if(userinput==0 && computerInput==2|| userinput==1 && computerInput==0 ||userinput==2 && computerInput==1) {
            System.out.println(" you win");
        }
        else{
            System.out.println(" lost");
        }
    }

}
