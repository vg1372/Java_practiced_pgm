import java.util.*;
public class userinput{
    public static void main(String are[]){

        int no1,no2;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter 1:");
        no1=sc.nextInt();
        System.out.println("Enter 2:");
        no2=sc.nextInt();
        System.out.println("No1 :"+no1);
        System.out.println("No2 :"+no2);
        
        System.out.println("Bit wise operations");
         System.out.println("AND :"+(no1 & no2));
          System.out.println("OR :"+(no1 | no2));
           System.out.println("NOT :"+(no1>>1 ));
            
            
    }
}