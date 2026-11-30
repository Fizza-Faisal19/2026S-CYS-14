class Stack {

    char[] arr;
    int top;

    Stack(int size) {
        arr = new char[size];
        top = -1;
    }

    void push(char value) {
        if (top == arr.length - 1) {
            System.out.println("Stack Overflow");
        } else {
            arr[++top] = value;
        }
    }

    char pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow");
            return '\0';
        }

        return arr[top--];
    }

    char peek() {
        if (isEmpty())
            return '\0';

        return arr[top];
    }

    boolean isEmpty() {
        return top == -1;
    }
}

public class Task32 {

    static boolean isBalanced(String str) {

        Stack s = new Stack(str.length());

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);

            if (ch == '(' || ch == '{' || ch == '[') {
                s.push(ch);
            }

            else if (ch == ')' || ch == '}' || ch == ']') {

                if (s.isEmpty())
                    return false;

                char open = s.pop();

                if (ch == ')' && open != '(')
                    return false;

                if (ch == '}' && open != '{')
                    return false;

                if (ch == ']' && open != '[')
                    return false;
            }
        }

        return s.isEmpty();
    }

    public static void main(String[] args) {

        String str = "{[()]}";

        if (isBalanced(str))
            System.out.println("Balanced");
        else
            System.out.println("Not Balanced");
    }
}