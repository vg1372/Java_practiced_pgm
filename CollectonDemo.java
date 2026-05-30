
import java.util.ArrayList;

class CollectonDemo
{
    public static void main(String[] args) {
        
        ArrayList<Employee> al=new ArrayList<Employee>();

        Employee e0=new Employee("raj@123",1,"pune","Raj",1234231456);
        Employee e1=new Employee("hari@123",2,"mumbai","Hari",1232351456);
        Employee e2=new Employee("sham@123",3,"pune","Sham",1567231456);
        Employee e3=new Employee("ram@123",4,"delhi","Ram",1238791456);
        Employee e4=new Employee("om@123",5,"mumbai","Om",1234238766);
        Employee e5=new Employee("rade@123",6,"Delhi","Rade",1234239996);

        al.add(e0);
        al.add(e1);
        al.add(e2);
        al.add(e3);
        al.add(e4);
        al.add(e5);
        // al.add(e4);
 
        for(Employee e: al){

            if(e.getLocat().equals("pune")){

            
        System.out.println("ID       :"+e.getId()+"Name     :"+e.getName()+"Phone    :"+e.getPhone()+"Location :"+e.getLocat()+"Email    :"+e.getEmail());
        // System.out.println("Name     :"+e.getName());
        // System.out.println("Phone    :"+e.getPhone());
        // System.out.println("Location :"+e.getLocat());
        // System.out.println("Email    :"+e.getEmail());
        System.out.println("===================================================== :");
       
        }
        }
    
    }
}