import java.util.Stack;

class IntegerStack {
    Stack<Integer> stack = new Stack<>();

    public void pushElement(int value) {
        stack.push(value);
        System.out.println(value + " pushed into stack.");
    }

    public void popElement() {
        if (stack.isEmpty()) {
            System.out.println("Stack is empty. Cannot pop.");
        } else {
            System.out.println("Popped element: " + stack.pop());
        }
    }

    public void checkEmpty() {
        if (stack.isEmpty()) {
            System.out.println("Stack is empty.");
        } else {
            System.out.println("Stack is not empty.");
        }
    }

    public void displayStack() {
        System.out.println("Stack: " + stack);
    }
}

public class Collections {
    public static void main(String[] args) {
        IntegerStack s = new IntegerStack();
        
        s.pushElement(10);
        s.pushElement(20);
  
        
        s.displayStack();

        s.popElement();


        s.checkEmpty();
    }
}