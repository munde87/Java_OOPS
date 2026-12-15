/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package S.garbage;

/**
 *
 * @author Dell
 */
class Employee{
    private int empid;
    private String empname;
    private int age;
    private static int nextid = 1;

    public Employee(String empname, int age) {
        this.empid = nextid++;
        this.empname = empname;
        this.age = age;
    }
    
    public void shownextId(){
        System.out.println("nextid: "+nextid);
    }
    public void showemp(){
        System.out.println("empid: "+empid);
        System.out.println("empname: "+empname);
        System.out.println("empage: "+age);
    }

    @Override
    protected void finalize() throws Throwable {
        super.finalize(); //To change body of generated methods, choose Tools | Templates.
        --nextid;
    }
    
    
    
    
}


public class EmpTest {
    public static void main(String[] args){
        
        Employee e1 = new Employee("ramesh", 35);
        Employee e2 = new Employee("rakesh", 32);
        Employee e3 = new Employee("ganesh", 28);
        e1.shownextId();
        e2.shownextId();
        e3.shownextId();
        e1.showemp();
        e2.showemp();
        e3.showemp();
        {
             Employee e4 = new Employee("suresh", 29);
             Employee e5 = new Employee("chandan", 26);
             e4.shownextId();
             e5.shownextId();
             e4.showemp();
             e5.showemp();
             e4=e5=null;
             System.gc();
             System.runFinalization();
        }
        
        e3.shownextId();
}
}
