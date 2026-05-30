class arraysum{
	public void runningsum(int[] num){
		int i=0;
		System.out.print(" "+num[i]);
		for(i=1;i<num.length;i++){
			num[i]=num[i-1]+num[i];
			System.out.print(" "+num[i]);
		}
		
	}
	public static void main(String arg[]){
		 int[] array={3,2,4,6,5};
		 arraysum obj=new arraysum();
		 obj.runningsum(array);
	}
}


//output:3 5 9 15 20