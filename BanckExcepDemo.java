

public class BanckExcepDemo {
    int Balance;

    public void deposite(int amount){
        if(amount>0 ){
            Balance+=amount;
            System.out.println("Your Deposite is "+amount);
            System.out.print("Your Currunt Blance is "+Balance);
        }
        else{

            throw new InsufficientAmountOrBalance("Check Blance and Amount ! ");
        }
    }
    public static void main(String[] args) throws Exception {
        BanckExcepDemo b=new BanckExcepDemo();
        try{
        b.deposite(10);
    }
    catch(InsufficientAmountOrBalance e){
        System.out.println(" "+e);
        e.printStackTrace();
    }
    }
}


class InsufficientAmountOrBalance extends RuntimeException{

    public InsufficientAmountOrBalance(String msg) 
    {
        super(msg);
    }

    
}