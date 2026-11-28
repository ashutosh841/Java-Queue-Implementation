// Q1. Insert Elements into a Queue (Enqueue)

public class Question1 {

    int arr[] = new int[5];
    int front = 0;
    int rear = -1;

    void enqueue(int data) {
        if (rear == arr.length - 1) {
            System.out.println("Queue Overflow");
        } else {
            rear++;
            arr[rear] = data;
        }
    }

    void display() {
        if (rear == -1) {
            System.out.println("Queue is Empty");
        } else {
            System.out.print("Queue: ");
            for (int i = front; i <= rear; i++) {
                System.out.print(arr[i] + " ");
            }
        }
    }

    public static void main(String[] args) {
        Question1 q = new Question1();

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.enqueue(50);

        q.display();
    }
}