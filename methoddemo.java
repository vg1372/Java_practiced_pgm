class method{
	public void m1(){
		System.out.println("Method first");
	}
	
	public void m2(){
		m1();
		
		System.out.println("Method Second");
	}
	
	public void m3(){
		m2();
		System.out.println("Method third");
	}
}
class methoddemo{
	public static void main(String arg[]){
		method m=new method();
		m.m3();
		
	}
}