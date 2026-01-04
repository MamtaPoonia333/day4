package Stack;

public class implemention {
    static class Node {
        int data;
        Node next;
        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }
    public static void push(int[] stack, int top, int value) {
        if (top == stack.length - 1) {
            System.out.println("Stack Overflow");
            return;
        }
        stack[++top] = value;
        System.out.println(value + " pushed to stack");
    }
    public static int pop(int[] stack, int top) {
        if (top == -1) {
            System.out.println("Stack Underflow");
            return -1;
        }
        int value = stack[top--];
        System.out.println(value + " popped from stack");
        return value;
    }
    public static void display(int[] stack, int top) {
        if (top == -1) {
            System.out.println("Stack is empty");
            return;
        }
        System.out.println("Stack elements:");
        for (int i = top; i >= 0; i--) {
            System.out.println(stack[i]);
        }
    }
    public static void pushLL(Node head, int value) {
        Node newNode = new Node(value);
        newNode.next = head.next;
        head.next = newNode;
        System.out.println(value + " pushed to stack");
    }
    public static int popLL(Node head) {
        if (head.next == null) {
            System.out.println("Stack Underflow");
            return -1;
        }
        Node temp = head.next;
        head.next = head.next.next;
        System.out.println(temp.data + " popped from stack");
        return temp.data;
    }
}
