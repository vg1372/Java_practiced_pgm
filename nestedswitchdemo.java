
import java.util.Scanner;

public class nestedswitchdemo {
    public static void main(String[] args) {
        int ch1,ch2;
        System.out.println("1)Days\n 2)Months\n");
        System.out.print("Enter your choise :");
        Scanner sc=new Scanner(System.in);
        ch1=sc.nextInt();
        switch(ch1){
            
                
            case 1: 
                    
                    System.out.println("1)Sun\n 2)Mon\n 3)Tue\n");
                    System.out.println("Enter You Choise :");
                    int c=sc.nextInt();
            switch(c){

            case 1:System.out.println("Sunday");
            break;

            case 2:System.out.println("Monday");
            break;

            case 3:System.out.println("Tuesday");
            break;

            default:System.out.println("Good nigt bro !");
            }
            break;

            case 2:System.out.println("1)Jan\n 2)Feb\n 3)Mar\n");
                    System.out.println("Enter You Choise :");
                    int c1=sc.nextInt();
            switch(c1){

            case 1:System.out.println("January");
            break;

            case 2:System.out.println("Februry");
            break;

            case 3:System.out.println("March");
            break;

            default:System.out.println("Good nigt Mitra !");
            }
            break;

            default:System.out.println("Enter Write bro !");


        }

    }
    
}
