class CircularQueue {
    private int size;
    private int front, rear;
    private int[] arr;

    CircularQueue(int size) {
        this.size = size;
        arr = new int[size];
        front = rear = -1;
    }

    // Enqueue (Insert)
    void enqueue(int value) {
        if ((rear + 1) % size == front) {
            System.out.println("Queue is full!");
            return;
        }
        if (front == -1) {  // first element
            front = 0;
        }
        rear = (rear + 1) % size;
        arr[rear] = value;
        System.out.println(value + " inserted");
    }

    // Dequeue (Remove)
    void dequeue() {
        if (front == -1) {
            System.out.println("Queue is empty!");
            return;
        }
        System.out.println(arr[front] + " removed");

        if (front == rear) {  // only one element was present
            front = rear = -1;
        } else {
            front = (front + 1) % size;
        }
    }

    // Peek (Front element)
    void peek() {
        if (front == -1) {
            System.out.println("Queue is empty!");
        } else {
            System.out.println("Front element: " + arr[front]);
        }
    }

    // Display
    void display() {
        if (front == -1) {
            System.out.println("Queue is empty!");
            return;
        }
        System.out.print("Queue: ");
        int i = front;
        while (true) {
            System.out.print(arr[i] + " ");
            if (i == rear) break;
            i = (i + 1) % size;
        }
        System.out.println();
    }

    // Demo main method
    public static void main(String[] args) {
        CircularQueue q = new CircularQueue(5);
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.enqueue(50); // Should show "Queue is full!"
        q.display();
        q.dequeue();
        q.display();
        q.peek();
    }
}