class fact{
	public int factorial(int n){
		if(n==0||n==1){
			return 1;
		}else{
			return n * factorial(n-1);
		}
	}
}
class factdemo{
	public static void main(String arg[]){
		fact f=new fact();
		
		System.out.print(f.factorial(5));
	}
}