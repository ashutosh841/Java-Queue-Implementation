// Q5. Perform Multiple Operations on Queue

public class Question5 {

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

    void dequeue() {
        if (front > rear) {
            System.out.println("Queue Underflow");
        } else {
            System.out.println("Deleted Element: " + arr[front]);
            front++;
        }
    }

    void display() {
        System.out.print("Queue: ");
        for (int i = front; i <= rear; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    void displayFront() {
        if (front <= rear) {
            System.out.println("Front: " + arr[front]);
        }
    }

    void displayRear() {
        if (front <= rear) {
            System.out.println("Rear: " + arr[rear]);
        }
    }

    public static void main(String[] args) {

        Question5 q = new Question5();

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);

        q.dequeue();

        q.enqueue(40);
        q.enqueue(50);

        q.display();
        q.displayFront();
        q.displayRear();
    }
}