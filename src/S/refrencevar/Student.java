/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package S.refrencevar;

/**
 *
 * @author Dell
 */
public class Student {
    int rno;
    public static void main(String[] args){
        Student stu = new Student();
        stu.rno = 100;
        System.out.println("stu.rno: "+stu.rno);
        Student stu1;
        stu1 = stu;
        stu1.rno = 200;
        System.out.println("stu.rno: "+stu.rno+ "stu1.rno: " +stu1.rno);
        A a = new A();
        a.getA(stu1);
        System.out.println("stu.rno: "+stu.rno+ "stu1.rno: " +stu1.rno);


    }
    
}

class A{
    public void getA(Student stu2){
        stu2.rno = 300;
    }
}
