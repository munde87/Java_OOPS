/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package S.Inhritance.AbstaractClass;

/**
 *
 * @author Dell
 */
abstract class STACK{
    public abstract void push(int item);
    public abstract int pop();
}

class STACKIMPL extends STACK{
    int[] stck;
    int top = -1;

    public STACKIMPL(int size) {
        stck = new int[size];
    }
    
 @Override
 public void push(int item){
  if(top == stck.length-1)
      System.out.println("Stack overflow");
  else
      stck[++top] = item;
 }
 
 @Override
  public int pop(){
    if(top == -1){
        System.out.println("Stack underflow");
    return 0;
    }
    else
        return stck[top--];
     
 }
 
    
}

public class STACKTEST {
    public static void main(String[] args){
        STACK st = new STACKIMPL(10);
        for(int i = 1; i<10; i++)
            st.push(i);
        
        for(int i = 1; i<10; i++){
            System.out.println("Popped element is: "+st.pop());
        }
        
    }
}
