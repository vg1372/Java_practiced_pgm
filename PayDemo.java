class Payment{

    public void pay(){

        System.err.println("Cash Pay ! ");
    }

}

class PhonePay extends Payment{

    @Override
    public void pay(){

        System.err.println("Cash Pay ! ");
    }

}

class G_Pay extends Payment{

     @Override
     public void pay(){

        System.err.println("Cash Pay ! ");
    }

}

class Card_Pay extends Payment{

     @Override
     public void pay(){

        System.err.println("Cash Pay viya card ! ");
    }

}

class PayDemo{
    public static void main(String[] args) {
        Card_Pay c=new Card_Pay();
        c.pay();

        PhonePay p=new PhonePay();
        p.pay();

        G_Pay G=new G_Pay();
        G.pay();

    }
}