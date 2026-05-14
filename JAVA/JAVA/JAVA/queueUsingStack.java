
import java.util.Stack;

public class queueUsingStack {
    public static void main(String[] args) {
        queueUsingStack q = new queueUsingStack();
        q.add(1);
        q.add(2);
        q.add(3);
        System.out.println(q.remove()); // 1
        System.out.println(q.peek());   // 2
        System.out.println(q.isEmpty()); // false
    }
    //insert efficient

    Stack<Integer> stack1 = new Stack<>();
    Stack<Integer> stack2 = new Stack<>();

    public void add(int x) {
        stack1.push(x);
    }
    public int remove() {
        while(!stack1.isEmpty()) {
            stack2.push(stack1.pop());
        }

        int removedElement = stack2.pop();
        while(!stack2.isEmpty()) {
            stack1.push(stack2.pop());
        }
        return removedElement;
    }
    public int peek() {
        while(!stack1.isEmpty()) {
            stack2.push(stack1.pop());
        }

        int peekedElement = stack2.peek();
        while(!stack2.isEmpty()) {
            stack1.push(stack2.pop());
        }
        return peekedElement;
    }
    public boolean isEmpty() {
        return stack1.isEmpty();
    }

    //remove efficient 
   
    
}
