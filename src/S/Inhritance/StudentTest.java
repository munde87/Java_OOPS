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
class Student implements Cloneable{
    int sid;
    String sname;

    Student(int sid, String sname) {
        this.sid = sid;
        this.sname = sname;
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone(); //To change body of generated methods, choose Tools | Templates.
    }
}
    
public class StudentTest {
    public static void main(String[] args)
    {
        Student stu = new Student(100, "Alex");
        System.out.println("Student Id: "+stu.sid+"\nStudent Name: "+stu.sname);
            Student stu1 = null;
        try
        {
            stu1=(Student)stu.clone();
        }
        catch (Exception ex)
        {
         System.out.println(ex);  
        }
        System.out.println("Student Id: "+stu1.sid+"\nStudent Name: "+stu1.sname);
    }
}