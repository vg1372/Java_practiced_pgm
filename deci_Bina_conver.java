public class deci_Bina_conver {

    static void binfun(int n){

        int[] array=new int[100];
        int c=0;
        while(n>0){
            array[c]=n%2;
            n=n/2;
            c++;

        }
        for(int i=c-1;i>=0;i--){
            System.out.print(array[i]);
        }
 
    }
    public static void main(String[] args) {
        int n=6;
        System.out.print("n:"+n);

        System.out.print("Binary :");
        binfun(n);
    }
    
}
