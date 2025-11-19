class simplequeue 
{
    int f, r = -1;
    int size = 5;
    int arr[] = new int[size];

    void enqueue(int data)
    {
        if(f == -1);
        {
            f++;
            r++;
            arr[r] = data;
        }
    }
    
}