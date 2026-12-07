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
class Univercity{
    private String sname;
    private int rno, m1, m2, m3, m4, m5;
    
    public void setStudentDetails(int rno, String sname, int m1, int m2, int m3, int m4, int m5){
        this.rno = rno;
        this.sname = sname;
        this.m1 = m1;
        this.m2 = m2;
        this.m3 = m3;
        this.m4 = m4;
        this.m5 = m5;
    }
    
    
    public boolean isValidMarks(){
        if(m1>=0 && m1<=100 || m2>=0 && m2<=100 || m3>=0 && m3<=100 || m4>=0 && m4<=100 || m5>=0 && m5<=100)
            return true;
        
        else
            return false;
    }
    
    public boolean isPassFailed(){
        if(m1>=40 && m2>=40 && m3>=40 && m4>=40 && m5>=40)
            return true;
        else
            return false;
    }
    
    public int getTotal(){
        int total = m1+m2+m3+m4+m5;
        return total;
    }
    
    public double getPercentage(){
        double per = (getTotal())/5.0;
        return per;
    }
    
    public String getGrade(){
        String grade = null;
        
        double per = getPercentage();
        if(per>=90){
            grade = "A";
        }
        else if(per>=80){
        grade = "B";
        }
        else if(per>=70){
        grade = "C";
        }
        else if(per>=60){
        grade = "D";
        }
        else if(per>=50){
        grade = "Pass";
        }
        
         return grade;
        
    }
    
    public void display(){
        System.out.println("Student name: "+sname);
        System.out.println("Student rollNo: "+rno);

    }
    
}


class Result extends Univercity{
    
    public void getResult(){
        if(isValidMarks()){
             System.out.println("!!!STUDENT RESULT!!!");
           if(isPassFailed()){
               display();
               System.out.println("Result: Pass \t\t Student Total Grade: "+getGrade());
               System.out.println("Student Total marks: "+getTotal());
               System.out.println("Student Total percentage: "+getPercentage());
               
           } 
           else{
               System.out.println("Result: Failed \t\t Grade: Null");
               System.out.println("Student Total marks: "+getTotal());
               System.out.println("Student Total percentage: "+getPercentage());
           }
        }
        else
            System.out.println("Check Marks, and enter valid marks");
    }
}

public class StudentResultTest {
    public static void main(String[] args){
       Result r = new Result();
       r.setStudentDetails(1, "smash", 99, 89, 90, 98, 98);
       r.getResult();
       
    }
}
