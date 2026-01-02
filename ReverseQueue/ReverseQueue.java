public class ReverseQueue {

    static class Queue {
        int[] arr;
        int front, rear, size;

        Queue(int size) {
            this.size = size;
            arr = new int[size];
            front = 0;
            rear = -1;
        }

        void enqueue(int value) {
            arr[++rear] = value;
        }

        int dequeue() {
            return arr[front++];
        }

        boolean isEmpty() {
            return front > rear;
        }

        void reset() {
            front = 0;
            rear = -1;
        }

        void printQueue() {
            System.out.print("[");
            for (int i = front; i <= rear; i++) {
                System.out.print(arr[i]);
                if (i < rear) {
                    System.out.print(", ");
                }
            }
            System.out.println("]");
        }
    }

    static class Stack {
        int[] arr;
        int top;

        Stack(int size) {
            arr = new int[size];
            top = -1;
        }

        void push(int value) {
            arr[++top] = value;
        }

        int pop() {
            return arr[top--];
        }

        boolean isEmpty() {
            return top == -1;
        }
    }

    public static void main(String[] args) {

        Queue queue = new Queue(4);
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);

        System.out.print("Original Queue: ");
        queue.printQueue();

        Stack stack = new Stack(4);


        while (!queue.isEmpty()) {
            stack.push(queue.dequeue());
        }

        queue.reset();

        while (!stack.isEmpty()) {
            queue.enqueue(stack.pop());
        }

        System.out.print("Reversed Queue: ");
        queue.printQueue();
    }
}
