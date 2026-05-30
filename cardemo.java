class car{
	String model;
	static int wheels=4;
	
	car(String m){
		model=m;
	}
	void drive(){
		int speed=80;
		System.out.println("Car model:"+model);
		System.out.println("Car wheels:"+wheels);
		System.out.println("Car speed:"+speed+"per/hrs");
		
	}

}
class cardemo{
	public static void main(String arg[]){
		car c=new car("Ford");
		c.drive();
	}
}