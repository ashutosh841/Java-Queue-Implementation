// Q4. Display the Rear Element of Queue

public class Question4 {

    int arr[] = {5, 10, 15, 20, 25};
    int front = 0;
    int rear = 4;

    void displayRear() {
        if (front > rear) {
            System.out.println("Queue Underflow");
        } else {
            System.out.println("Rear Element: " + arr[rear]);
        }
    }

    public static void main(String[] args) {

        Question4 q = new Question4();

        q.displayRear();
    }
}