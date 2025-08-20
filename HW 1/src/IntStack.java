public class IntStack
{
    private static final int MAX_SIZE = 100;
    private int[] stackArray;
    private int top;

    public IntStack()
    {
        stackArray = new int[MAX_SIZE];
        top = 0; 
    }
    public void push(int x)
    {
        if (top >= MAX_SIZE) {
            System.out.println("Stack is full! Cannot push " + x);
            return;
        }
        
        stackArray[top] = x;
        top++;
    }

    public int pop()
    {
        if (top == 0) {
            return -1;
        }
        top--;
        return stackArray[top];
    }
}
