// Q2. Delete an Element from Queue (Dequeue)

public class Question2 {

    int arr[] = {10, 20, 30, 40, 50};
    int front = 0;
    int rear = 4;

    void dequeue() {
        if (front > rear) {
            System.out.println("Queue Underflow");
        } else {
            System.out.println("Deleted Element: " + arr[front]);
            front++;
        }
    }

    void display() {
        if (front > rear) {
            System.out.println("Queue is Empty");
        } else {
            System.out.print("Queue: ");
            for (int i = front; i <= rear; i++) {
                System.out.print(arr[i] + " ");
            }
        }
    }

    public static void main(String[] args) {

        Question2 q = new Question2();

        q.dequeue();
        q.display();
    }
}