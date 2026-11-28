// Q3. Find the Front Element of Queue

public class Question3 {

    int arr[] = {15, 25, 35, 45, 55};
    int front = 0;
    int rear = 4;

    void displayFront() {
        if (front > rear) {
            System.out.println("Queue Underflow");
        } else {
            System.out.println("Front Element: " + arr[front]);
        }
    }

    public static void main(String[] args) {

        Question3 q = new Question3();

        q.displayFront();
    }
}