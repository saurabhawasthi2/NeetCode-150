package Stack;

import java.util.Stack;

public class JavaStack {

    public static void main(String[] args) {

        Stack<Integer> stack = new Stack<>();
        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println(stack.peek());
        System.out.println(stack.pop());
        System.out.println(stack.size());
        System.out.println(stack.getFirst());
        System.out.println(stack.getLast());
        System.out.println(stack.empty());
        System.out.println(stack.search(10));
        System.out.println(stack.capacity());
        System.out.println(stack.contains(10));

    }
}
