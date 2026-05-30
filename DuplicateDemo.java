class DuplicateDemo{
    public static void main(String arg[]){

        Object a[]={"Ram","Hari",2,5,2};

        int c=0;

        for(int i=0;i<a.length;i++){
            for(int j=0;j<=i;j++){
                if(a[i] ==(a[j]))
                 {
                       c++;
                    
                }


            }
            if(c == 1){
                System.out.println(" "+a[i]);
            }8
        }
    }
}