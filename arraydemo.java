import java.util.Scanner;

class arraydemo{


	Info[] stud(){

		Info[] z = new Info[5];
		Scanner sc=new Scanner(System.in);
		for(int i=0;i<5;i++){
			
				z[i]=new Info(); 

				z[i].id=sc.nextInt();
				z[i].name=sc.next();
				z[i].addre=sc.next();
		}

		return z;
	}
	public static void main(String arg[]){

		

		arraydemo obj=new arraydemo();
		Info[] d=obj.stud();

		for(int i=0;i<d.length;i++){

			System.out.println("\n Id  :"+d[i].id + "\n Name :" +d[i].name+ "\n Addre :" +d[i].addre);
			System.out.println("================================================================ ");
		}
		
	
	}

}