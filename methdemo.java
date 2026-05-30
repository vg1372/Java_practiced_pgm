class sgmethod{
private int age;
	public void setAge(int age){
		if(age<=0){
			System.out.print("Enter valid age");
		}
		this.age=age;
	}
	public int getAge(){
		return age;
	}

}
class methdemo{
	public static void main(String arg[])
	{
		sgmethod sg=new sgmethod();
		sg.setAge(-1);
		int x=sg.getAge();
		System.out.print("Age is:-"+x);
	}

}