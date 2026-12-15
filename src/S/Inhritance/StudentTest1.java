/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package S.Inhritance;

/**
 *
 * @author Dell
 */
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;


class Student1 implements Serializable
{
    int sid;
    String sname;

    public Student1(int sid, String sname) {
        this.sid = sid;
        this.sname = sname;
    }
    
}
public class StudentTest1 {
    public static void main (String [] args)
    {
        Student1 stu = new Student1 (100, "Alex");
        
        try
        {
            FileOutputStream fout = new FileOutputStream("E:\\JAVA REPO\\Project\\A.txt");
            ObjectOutputStream oos = new ObjectOutputStream(fout);
            oos.writeObject(stu);
            fout.close();
            oos.close();
            
            ObjectInputStream oin = new ObjectInputStream(new FileInputStream("E:\\JAVA REPO\\Project\\A.txt"));
            Student1 s = (Student1) oin.readObject();
            oin.close();
        }
        catch(Exception ex)
        {
            System.out.print("Ex: "+ex);
        }
    }
}
