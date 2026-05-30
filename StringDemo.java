public class StringDemo {

    public static void main(String[] args) {
        
        String s="  Hello Ram";

        String s1=new String(s);

        System.out.println(""+s1);
        System.out.println(""+s1.length());
        System.out.println(""+s1.isEmpty());
        System.out.println(""+s1.toLowerCase());
        System.out.println(""+s1.toUpperCase());
        System.out.println(""+s1.trim());
        System.out.println(""+s1.hashCode());
        System.out.println(""+s1.isBlank());
        

    }
    
}
