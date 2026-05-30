public class Calculator{

    public static void calculate(cal obj){

        obj.calculation(10,20);
    }
    public static void main(String[] args) {

        // Calculator c=new Calculator();
        Calculator.calculate((a,b)->System.out.println("Add :"+(a+b)));
        Calculator.calculate(( a, b)->{

        System.out.println("Substracton Success :"+(a-b));
    });

        
    }
}