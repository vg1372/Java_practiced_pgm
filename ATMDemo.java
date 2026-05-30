
import java.util.Scanner;

public class ATMDemo {
    public static void main(String[] args) {

        Scanner sc=new Scanner(System.in);
        int pin=1234;
        int attempt=0;
        System.out.print("Enter your pin : ");
        outer:
      
        do{
            int userpin=sc.nextInt();
            if(pin==userpin){
                System.out.println("welcome on ATM !");
                int cho;
            do{
                System.out.println(" \n1)Deposit\n 2)Widrall\n 3)check_bal\n 4)Exit\n");
                System.out.print("Enter Your choice :");
                cho=sc.nextInt();
                int  Balance =1000;
                
                if(cho==1){
                    System.out.print("Enter your Deposit amount :");
                    double amount=sc.nextDouble();
                    if(amount>0){
                        Balance+=amount;
                    System.out.print("Deposited ....After Balance :"+Balance +"\n");
                    }
                    else{
                    System.out.println("Enter valid balance !");
                    }
                    
                }
                else if (cho==2) {
                    System.out.print("Enter Widra amount :");
                    double amount=sc.nextDouble();
                    if(amount<=Balance && amount>0){
                        System.out.println("Your Widral amount is :"+amount);
                        Balance+=amount;
                        System.out.print("Your Currunt Bla :"+Balance);
                        

                    }else{
                        System.out.println("Enter Valid amount !");
                    } 
                
                }else if(cho==3){
                    System.out.println("Your Cuure Bal is :"+Balance);

                }
                
            }while(cho!=4);
                break outer;
            }
            else{

                attempt ++;
               
                if(attempt<=3){
                    System.out.println("Enter coorect pin ,You left"+ (3-attempt));
                    System.out.println("Enter pass again !");
                }
                else{
                    System.out.println("Your account is bloked");
                }
                }

        }while(true);

    }
    
}
