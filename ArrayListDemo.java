
import java.util.ArrayList;



class ArrayListDemo{


   
          


    public static void main(String[] args) {
       
        
        ArrayList<Vg> a=new ArrayList<Vg>();

         Vg v=new Vg(1,"Ram");
          Vg v1=new Vg(2,"Hsri");

          a.add(v);
          a.add(v1);

        for(int i=0;i<a.size();i++){

          System.out.println("iD     :"+a.get(i).getId());
          System.out.println("Name  :"+a.get(i).getName());

          System.out.println("======================================================================");

        }
    

    }
    
}