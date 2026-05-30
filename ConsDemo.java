

class ConsDemo{

    public ConsDemo(){
        int a=10,b=20,c;
        c=a+b;
        System.out.println("0 :"+c);
        
    }

    public ConsDemo(int a,int b){
     System.out.println("1 :"+a+b);
    
    }

    public   ConsDemo(float a,float b){
      
        
         System.out.println("2 :"+a+b);
    
    }

    public   ConsDemo(int a,float b){
        
         System.out.println("3 :"+a+b);
    
  
    }
    public static void main(String[] args) {
        
        ConsDemo c=new ConsDemo(10,20);
    }
    
}