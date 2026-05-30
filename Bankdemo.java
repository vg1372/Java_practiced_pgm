
class Bankaccount{
	String accountholdername;
	double balance;
	static String bankname="Global Indian BANK !";
	
	Bankaccount(String name,double initialbalance){
		accountholdername=name;
		balance=initialbalance;
	}
	public void deposit(double amount){
		double transactionfees=2;
		balance=balance+amount-transactionfees;
		System.out.println("Holder Name:-"+accountholdername);
		System.out.println("Bankname:-"+bankname);
		System.out.println("Deposit Amount:-"+amount);
		System.out.println("Transaaction Fess:-"+transactionfees);
		System.out.println("Total Balance:-"+balance);
		
		
		
	}

}
public class Bankdemo{
	public static void main(String arg[]){
		Bankaccount b1=new Bankaccount("Ram",100);
		b1.deposit(100);
	}

}