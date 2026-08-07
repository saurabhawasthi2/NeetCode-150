package Stack;

import java.util.ArrayList;
import java.util.List;

public class MyStack {

    List<Integer> stack;

    public MyStack(List<Integer> stack) {
        this.stack = new ArrayList<>();
    }

    // Return Peek ya Top Element
    public int top(){

        return stack.getLast();  // stack.get(stack.size() - 1);
    }

    // Return Boolean Stack is Empty or Not
    public boolean isEmpty(){

        return stack.size() == 0;
    }

    // Return Size of Stack
    public int size(){

        return stack.size();
    }
    // To Insert data into Stack

    public int push(int data){

        stack.add(data);
        return data;
    }

    // To Remove data from Stack
    public int pop(){

        if(isEmpty()){
            System.out.println("Stack is Empty");
            return -1;
        }
        int data = stack.getLast();  // stack.get(stack.size() - 1);
        stack.removeLast();  // stack.remove(stack.size() - 1);
        return data;
    }


}
