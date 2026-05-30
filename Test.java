
import java.util.function.Consumer;

class  Test{
    public static void main(String[] args) {
        
       
       Consumer<Integer[]> c=(a)->{

        for (Object elem : a) {
             System.out.println("Value :"+elem);
            
        }
        
       
    
    };

        c.accept(new Integer[] {11,22,33,44,55});
    }

}