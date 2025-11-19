public class circularqueue {
    int f, r = -1;
    int size = 5;
    int arr[] = new int[size];

    void enqueue(int data)
    {
        if(f == -1)
        {
            f++;
            r++;
            arr[r] = data;
        }
        else if(r < size - 1)
        {
            r++;
            arr[r] = data;
        }
        else if (r == size)
        {
            r =(r + 1) % size;
            arr[r] = data;
        }
        else
        {
            System.out.println("Queue is full");
        }
    }

    //Dequeue
    void dequeue()
    {
        if (f == -1)
        {
            System.out.println("Queue Is Empty");
        }
        else
        {
            System.out.println(arr[f] + " Removed");
            f++;
        }
    }

    //Peek
    void peek()
    {
        if (f==-1)
        {
            System.out.println("Queue Is Empty");
        }
        else
        {
            System.out.println("Front Element Is : " + arr[f]);
        }
    }
    //Display
    void Display()
    {
        if (f == -1)
        {
            System.out.println("Queue Is Empty");
            return;
        }


        for (int i = f; i <= r; i++)
        {
            System.out.print("Queue :" + arr[i] + " ");
        }
        System.out.println("\n");
    }
    public static void main(String[] args) {
        circularqueue q = new circularqueue();
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.enqueue(50);

        q.Display();


        q.dequeue();
        q.dequeue();

        q.Display();
        
        q.dequeue();
        q.enqueue(60);
        q.enqueue(70);

        q.peek();
        q.Display();
    }
}
