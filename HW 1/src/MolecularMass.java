import java.util.Scanner; 

public class MolecularMass {
    static class IntStack {
        private static final int MAX_SIZE = 200;
        private int[] stackArray;
        private int top; 

        public IntStack() {
            stackArray = new int[MAX_SIZE];
            top = 0;
        }

        public void push(int value) {
            if (top >= MAX_SIZE) {
                System.out.println("Error: overflow");
                return;
            }
            stackArray[top] = value;
            top++;
        }

        public int pop() {
            if (top == 0) {
                return -1;
            }
            top--;
            return stackArray[top];
        }

        public boolean isEmpty() {
            return (top == 0);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the molecule: ");
        String formula = scanner.nextLine();
        IntStack stack = new IntStack();
        for (int i = 0; i < formula.length(); i++) {
            char ch = formula.charAt(i);

            switch (ch) {
                case 'H':
                    stack.push(1);
                    break;

                case 'C':
                    stack.push(12);
                    break;

                case 'O':
                    stack.push(16);
                    break;

                case '(':
                    stack.push(0);
                    break;

                case ')':
                    int sum = 0;
                    int poppedValue = stack.pop();
                    while (poppedValue != 0 && poppedValue != -1) {
                        sum += poppedValue;
                        poppedValue = stack.pop();
                    }
                    stack.push(sum);
                    break;

                default:
                    if (Character.isDigit(ch)) {
                        int multiplier = ch - '0'; 
                        int topValue = stack.pop(); 
                        topValue *= multiplier;
                        stack.push(topValue);
                    }
                    break;
            }
        }
        int totalMass = 0;
        while (!stack.isEmpty()) {
            totalMass += stack.pop();
        }

        System.out.println("The molecular mass of " + formula + " is " + totalMass);
    }
}
