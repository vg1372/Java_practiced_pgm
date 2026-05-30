public class pattern_1 {
    public static void main(String arg[]){
        
        // for(int i=1;i<=n;i++){
        //     for(int j=1;j<=n;j++){
        //         System.out.print(""+j);
        //     }
        //     System.out.println();

        // }

        // for(int i=1;i<=n;i++){
        //     for(int j=1;j<=n;j++){
        //         System.out.print("*");
        //     }
        //     System.out.println();

        // }

        // for(int i=0;i<n;i++){
        //     char ch='A';
        //     for(int j=0;j<n;j++){
        //         System.out.print(""+ch);
        //         ch++;
        //     }
        //     System.out.println();

        // }


        // char c='A';
        // for(int i=1;i<=3;i++){
        //     for(int j=1;j<=3;j++){
        //         System.out.print(""+c);
        //         c++;
        //     }
        //     System.out.println();

        // }


        // for(int i=1;i<=n;i++){
        //     for(int j=1;j<=i;j++){
        //         System.out.print(" * ");
        //     }
        //     System.out.println();

        // }


        // for(int i=1;i<=n;i++){
        //     for(int j=1;j<=i;j++){
        //         System.out.print(""+i);
        //     }
        //     System.out.println();

        // }   

       
        
    //     for(int i=1;i<=n;i++){
    //         for(int j=1;j<=i;j++){
    //             System.out.print(""+j);
    //         }
    //         System.out.println();

    //     }   
    // }

    // 1
    // 21
    // 321
    // 4321

    //    for(int i=1;i<=n;i++){
    //     for(int j=i;j>0;j--){
    //         System.out.print(""+j);
    //     }
    //      System.out.println();

    //    }

    //   char a='A';
    //  for(int i=1;i<=n;i++){
    //     for(int j=1;j<=i;j++){
    //         System.out.print(""+a);
    //         a++;
    //     }
    //      System.out.println();

    //   
    
    // A
    // BA
    // CBA
    // DCBA
     
    // for(int i=1;i<=n;i++)
        
    // {
    //     for(int j=i;j>=1;j--){
    //         System.out.print((char)(64+j));
          
    //     }

    //     System.out.println();
    // }

    // 1111
    //  222
    //   33
    //    4
  int n=5;
   for(int i=0;i<n;i++){
    for(int j=0;j<i;j++){
        System.out.print(" ");
    }
    for(int j=0;j<n-i;j++){
        System.out.print((i+1));
    }

    
     System.out.println();
   }

    
}
}
    