package Stack;

import java.util.Stack;


class Node {
    int val;
    int min;
    Node(int val, int min) {
        this.val = val;
        this.min = min;
    }

}

public class MinStack{

    Stack<Node> stack;

    public MinStack() {

        stack = new Stack<Node>();
    }

    public void push(int val) {

        if(stack.isEmpty()){
            stack.push(new Node(val, val));
        }else{
            int min = Math.min(val, stack.peek().min);
            stack.push(new Node(val, min));
        }
    }

    public void pop() {

        if (!stack.isEmpty()) {
            stack.pop();
        }
    }

    public int top() {

        if (!stack.isEmpty()) {
            return stack.peek().val;
        }
        return -1; // or throw an exception
    }

    public int getMin() {

        if (!stack.isEmpty()) {
            return stack.peek().min;
        }
        return -1; // or throw an exception
    }




}
