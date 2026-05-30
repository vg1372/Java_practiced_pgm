public class Sum_of_Fibonacci_Numbers {
    public static void main(String[] args) {
        int f=0;
        int s=1;
        for (int i = 0; i < 10; i++) {
        int r=f+s;
        System.out.println(""+f);
        f=s;
        s=r;    
        }
        

    }
}
