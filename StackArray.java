import java.util.Arrays;
import java.util.EmptyStackException;

public class StackArray<T> {
    private static final int DEFAULT = 2;
    private int top;
    private T[] stack;

    public StackArray() {
        this(DEFAULT);
    }

    public StackArray(int initialCapacity) {
        top = 0;
        stack = (T[]) (new Object[initialCapacity]);
    }

    public void push(T element) {
        if (size() == stack.length) {
            expand();
        }
        stack[top] = element;
        top++;
    }

    private void expand() {
        stack = Arrays.copyOf(stack, stack.length * 2);
    }

    public T pop() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        top--;
        T removed = stack[top];
        stack[top] = null;
        return removed;
    }

    public T peek() {
        if (isEmpty()) {
            throw new EmptyStackException();
        }
        return stack[top - 1];
    }

    public void display() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return;
        }
        System.out.println("Stack Elements:");
        for (int i = 0; i < top; i++) {
            System.out.println(stack[i] + " ");
        }
        System.out.println();
    }

    public boolean isEmpty() {
        return top == 0;
    }

    public int size() {
        return top;
    }

    public static void main(String[] args) {
        // ✅ Nooca data-ga waa String, magacyada qudaarta
        StackArray<String> vegetableStack = new StackArray<>(2);
        vegetableStack.push("Bocor");
        vegetableStack.push("Karooto");
        vegetableStack.push("Basal");
        vegetableStack.display();

        System.out.println("-----------------------");
        String removedElement = vegetableStack.pop();
        System.out.println("Element Removed: " + removedElement);
        System.out.println("Top element now: " + vegetableStack.peek());
        System.out.println("Current Size: " + vegetableStack.size());
        System.out.println("Is Stack Empty: " + vegetableStack.isEmpty());
    }
}
