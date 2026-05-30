import java.io.*;
class FileDemo extends Exception{ 

    public void CreateFile() throws IOException{

        File f=new File("C:\\Users\\vaibh\\Desktop\\UserDemo.txt");
        f.createNewFile();

    }

    public void FileWrite() throws IOException{
        
            
        FileWriter fw=new FileWriter("C:\\Users\\vaibh\\Desktop\\UserDemo.txt",true);
        fw.write("To, \n The Principal,\n KIT COE Shelve, \n Pandharpur \n \n Subject:- I want leave. \n \n");
        fw.write("Reaspected sir, \n \n   I udersigned Mr.Vaibhav Godase. \n");
        fw.flush();
    
       

    }

   
    
    public void FileReader() throws IOException{

        
        FileReader fr=new FileReader("C:\\Users\\vaibh\\Desktop\\UserDemo.txt");
        int i;
       
        while((i=fr.read()) != -1){

            System.out.print(""+(char)i);
        }

    }

     public void FileDelete() throws IOException{

        
       File f=new File("C:\\Users\\vaibh\\Desktop\\FileDemo.txt");
        f.delete();
        System.out.println("File is deleted !");

    }
    public static void main(String[] args) {
        
        FileDemo d=new FileDemo();

        try{

        // // d.CreateFile();
        // //  d.FileWrite();
        // d.FileReader();
        d.FileDelete();

    }catch(IOException e){}
   
    }
}