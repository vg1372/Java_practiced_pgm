import java.util.*;
class input{
	int age;
	public void accept(){
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter age:-");
		 age=sc.nextInt();

	}
	public void display(){
		System.out.print("Age;-"+age);
	}
	public static void main(String arg[]){
		
		
		
		input i=new input();
		i.accept();
		i.display();
	}
}