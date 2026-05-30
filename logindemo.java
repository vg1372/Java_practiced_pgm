
import java.util.Scanner;

public class logindemo {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Username :");
        String user=sc.next();
        System.out.println("Enter Password :");
        int pass=sc.nextInt();

        if(user.equals("vaibhav") && pass==1234)
        {
            System.out.println("Login Successfully Bro !");


        }



    }
    
}
