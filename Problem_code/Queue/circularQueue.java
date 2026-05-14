import java.util.Scanner;

public class circularQueue {
    public static void main(String[] args) {
        Scanner Sc=new Scanner(System.in);

        System.out.println("enter length of Queue");
        int n=Sc.nextInt();
        CircularQueue cq=new CircularQueue(n);
        int y=0;
        while(y!=1){
            System.out.println("enter 1 for Insert, 2 for Remove, 3 for Front , 4 for display, 0 for end"); 
            int x=Sc.nextInt();
            switch(x){
                case 1:
                cq.insert();
                    break;
                case 2:
                cq.remove();
                    break;
                case 3:
                    System.out.println(cq.front());
                    break;
                case 4:
                  cq.display();
                    break;
                case 0:
                    y++;
            }
        }

    }
}

class CircularQueue{
    Scanner scanner=new Scanner(System.in);
    int front=0;
    int end=0;
    int size=0; 
    int n;
    int arr[];
    CircularQueue(int n){
        this.n=n;
        arr=new int[n];
    }
    public boolean  isFull(){
        return size>=n;
    }

    public boolean  isEmpty(){
        return end==0;
    }

    public void insert(){
        if(isFull()){
            System.out.println("Queue overflow");
        }
        else{
            System.out.println("enter number to add to queue");
            int x=scanner.nextInt();
            arr[end++]=x; 
            end=end%arr.length; // Wrap around if end exceeds array length
            size++;
           

        }
    }
    public void remove(){
        if(isEmpty()){
            System.out.println("Queue underflow");
            return; // Exit method to prevent invalid operation
        }
        int removed = arr[front];
        front=front%arr.length; // Wrap around if front exceeds array length
        size--;
        System.out.println("Removed element: " + removed);
    }
    public int front(){
        if(isEmpty()){
            System.out.println("Queue is empty");
            return -1;
        }
        else{
            return arr[front];
        }
    }
    public void display(){
        if(isEmpty()){
            System.out.println("Queue is empty");
            return;
        }
        System.out.print("Queue elements: ");
        int i=front;
        do {
            System.out.print(arr[i] + " -> ");
            i++;
            i=i%arr.length; 
        } while (i!=end);
        System.out.println("END");
       
    }

}
