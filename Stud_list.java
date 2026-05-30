
import java.util.Scanner;

public class Stud_list {
    
int id=0;
int i;
String name[]=new String[3];

Scanner sc=new Scanner(System.in);

public void info(){
    for(i=0;i<3;i++){
    System.out.print("Enter Sudent Name :");

     name[i]=sc.next();
    }

}
public void display(){
    for(i=0;i<3;i++){
    id++;
   
    System.out.println("Id :"+id);
    System.out.println("Name :"+name[i]);
    }
}
    
    public static void main(String are[]){
        Stud_list s1=new Stud_list();

        
            s1.info();
            
       

        
        
           
            s1.display();
    }
    
}
