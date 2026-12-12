package gr.aueb.cf.ch6;

public class StackApp {

    static int[] stack = new int[10];
    static int top = -1;

    public static void main(String[] args) {

    }
     public static void push(int value){
        if (isFull()) {
            System.out.println("Stack is full");
            return;
        }
        stack[++top] = value;
        }

     public static int pop(){
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return -1;
        }
        return stack[top--];
     }

     public static boolean isFull() {
         return top == stack.length - 1;
     }

     public static boolean isEmpty() {
         return top == -1;
     }
}