public class IntStackTest {
    public static void main(String[] args) {
        IntStack stack = new IntStack();

        // Attempt to pop from an empty stack
        System.out.println("Pop (empty): " + stack.pop()); // should print -1

        // Push some elements
        stack.push(10);
        stack.push(20);
        stack.push(30);

        // Pop and print
        System.out.println("Pop: " + stack.pop()); // should print 30
        System.out.println("Pop: " + stack.pop()); // should print 20
        
        // Push more
        stack.push(40);
        stack.push(50);
        
        // Pop everything
        System.out.println("Pop: " + stack.pop()); // should print 50
        System.out.println("Pop: " + stack.pop()); // should print 40
        System.out.println("Pop: " + stack.pop()); // should print 10
        
        // Once more, try popping from empty
        System.out.println("Pop (empty): " + stack.pop()); // should print -1
    }
}
