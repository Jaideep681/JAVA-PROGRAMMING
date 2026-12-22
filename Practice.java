
/* 
import java.io.*;

//Object Serialization
class Employee implements Serializable{
    int id;
    String name;
    float salary;
    void getdata() throws IOException{
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter id: ");
        id=Integer.parseInt(br.readLine());
        System.out.println("Enter name: ");
        name=br.readLine();
        System.out.println("Enter salary: ");
        salary=Float.parseFloat(br.readLine());
    }
    void display(){
        System.out.println("Employee ID: "+id+"\nName: "+name+"\nSalary: "+salary);
    }
}
public class Practice{
    public static void main(String[] args)  throws IOException{
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Enter how many employees: ");
        int n=Integer.parseInt(br.readLine());
        FileOutputStream fos=new FileOutputStream("employee.txt");
        ObjectOutputStream oos=new ObjectOutputStream(fos);
        for(int i=0; i<n; i++){
            Employee e=new Employee();
            e.getdata();
            e.display();
            oos.writeObject(e);
        }
        oos.close();
        fos.close();
    }
}

//Object Deserialization
public class Practice {
    public static void main(String[] args) throws IOException,ClassNotFoundException {
        FileInputStream fis = new FileInputStream("employee.txt");
        ObjectInputStream ois = new ObjectInputStream(fis);
        try {
            while (true) {
                Employee e = (Employee) ois.readObject();
                e.display();
            }
        } catch (EOFException e) {
            System.out.println("All employee records read successfully.");
        } finally {
            ois.close();
            fis.close();
        }
    }
}*/
// Write to read
/*import java.io.*;
public class Practice{
    public static void main(String[] args) throws IOException{
        BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
        FileWriter fw=new FileWriter("test.txt");
        System.out.println("Writing file: ");
        System.out.println("Enter content for file (test.txt): ");
        String str;
        str=br.readLine();
        for(int i=0;i<str.length();i++){
            fw.write(str.charAt(i));
        }
        fw.close();
        System.out.println("Reading file: ");
        FileReader fr=new FileReader("test.txt");
        int ch;
        while((ch=fr.read())!=-1){
            System.out.print((char)ch);
        }
        fr.close();
    }
}*/
//Read to write from one file to another file
import java.io.*;

public class Practice {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Reading file... ");
        FileReader fr = new FileReader("test.txt");
        FileWriter fw = new FileWriter("test1.txt");
        int ch;
        System.out.println("Write this content from test.txt to test1.txt: ");
        while ((ch = fr.read()) != -1) {
            fw.write((char) ch);
            System.out.print((char) ch);
        }
        fw.close();
        fr.close();
    }
}