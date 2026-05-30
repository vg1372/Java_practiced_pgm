import java.util.*;
class nestedswitch{
	public static void main(String arg[]){
	int ch,ch1;
	System.out.println("*..Select Following..*");
	System.out.print("1) Day \n 2) Month");
	System.out.println("Select your choice:");
	Scanner sc=new Scanner(System.in);
	ch=sc.nextInt();
	switch(ch){
		case 1:
		System.out.println("* Ok,Please select Day *");
		System.out.println("1) Monday \n 2) Tuesday \n 3)Wednusday");
		System.out.println("Select your choice:");
		ch1=sc.nextInt();
		
		switch(ch1){
			case 1:
			System.out.println("You are select Monday");
			break;
			case 2:
			System.out.println("You are select Tuesday");
			break;
			case 3:
			System.out.println("You are select wednusday");
			break;
			default:
			System.out.println("Good night ");
			
		}
		break;
		
		case 2:
		System.out.println("* Ok,Please select Months *");
		System.out.println("1) Jan \n 2) Feb \n 3)March");
		System.out.println("Select your choice:");
		ch1=sc.nextInt();
		
		switch(ch1){
			case 1:
			System.out.println("You are select Jan");
			break;
			case 2:
			System.out.println("You are select Feb");
			break;
			case 3:
			System.out.println("You are select March");
			break;
			default:
			System.out.println("Good night ");
			
		}
		break;
		default:
	System.out.println("Try Again !");
	break;
		
	}
	 sc.close();
	
	
	}
	
}