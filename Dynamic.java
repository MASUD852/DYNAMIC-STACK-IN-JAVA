
import java.util.Arrays;
//EXPLORE THE DYNAMIC STACK IN JAVA 
//USER DEFINE EXCEPTION CLASS 
class MyExceptionPrime extends Exception{
    public MyExceptionPrime(String msg){
        super(msg);
    }
}
class Explore{
    private int capacity=5;
    private int top=0;
    private int[] array=new int[this.capacity];
    private void grow(){
        int new_capacity=this.capacity*2;
        this.array=Arrays.copyOf(this.array, new_capacity);
        this.capacity=new_capacity;
    }
    public void push(int item){
        if(this.top==this.capacity){
            grow();
        }
        this.array[this.top]=item;
        this.top=this.top+1;
        //THE TIME COMPLEXITY IS O(1)
    }
    public void display() throws MyExceptionPrime{
        if(this.top==0){
            throw new MyExceptionPrime("NO ELEMENT IN THE STACK");
        }
        for(int i=this.top-1; i>=0; i--){
            System.out.printf("INDEX[%d]\tELEMENT:%d\n",i,this.array[i]);
        }
        System.out.println();
        /**
         * BEST CASE TIME COMPLEXITY IS O(1) WHEN THE CONDITION INSIDE THE IF IS SATISFIED
         * WORST CASE TIME COMPLEXITY IS O(n)
         */
    }
    public int pop() throws MyExceptionPrime{
        if(this.top==0){
            throw new MyExceptionPrime("THE STACK IS EMPTY NOW");
        }
        this.top=this.top-1;
        int item=this.array[this.top];
        return item;
        //THE TIME COMPLEXITY IS O(1)
    }
}
public class Dynamic{
    public static void main(String[] args){
        Explore explore=new Explore();
        explore.push(10);
        explore.push(20);
        explore.push(30);
        explore.push(40);
        explore.push(50);
        explore.push(60);
        explore.push(70);
        explore.push(80);
        try{
            System.out.println("THE REMOVE ITEM IS:"+explore.pop());
            System.out.println("THE REMOVE ITEM IS:"+explore.pop());
            System.out.println("THE REMOVE ITEM IS:"+explore.pop());
            System.out.println("THE REMOVE ITEM IS:"+explore.pop());
            System.out.println("THE REMOVE ITEM IS:"+explore.pop());
        }catch(MyExceptionPrime error){
            System.out.println(error.getMessage());
        }
        try{
            explore.display();
        }catch(MyExceptionPrime error){
            System.out.println(error.getMessage());
        }
    }
}