

import java.util.Scanner;

public class customeQueue {
    public static void main(String[] args) {
        Scanner Sc=new Scanner(System.in);

        System.out.println("enter length of Queue");
        int n=Sc.nextInt();
        Queue q=new Queue(n);
        int y=0;
        while(y!=1){
            System.out.println("enter 1 for Insert, 2 for Remove, 3 for Front , 4 for display, 0 for end"); 
            int x=Sc.nextInt();
            switch(x){
                case 1:
                    q.insert();
                    break;
                case 2:
                    q.remove();
                    break;
                case 3:
                    System.out.println(q.front());
                    break;
                case 4:
                    for(int i=0;i<q.end;i++){
                        System.out.print(q.arr[i]+" <- ");
                    }
                    System.out.println("END");
                    break;
                case 0:
                    y++;
            }
        }

    }
}

class Queue{
    Scanner scanner=new Scanner(System.in);
    int end=0;
    int n;
    int arr[];
    Queue(int n){
        this.n=n;
        arr=new int[n];
    }
    public boolean  isFull(){
        return end>=n;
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
           

        }
    }
    public void remove(){
        if(isEmpty()){
            System.out.println("Queue underflow");
            return; // Exit method to prevent invalid operation
        }
        int removed = arr[0];
        // Shift elements to the left
        for(int i = 1; i < end; i++){
            arr[i - 1] = arr[i];
        }
        end--;
        System.out.println("Removed element: " + removed);
    }
    public int front(){
        if(isEmpty()){
            System.out.println("Queue is empty");
            return -1;
        }
        else{
            return arr[0];
        }
    }

}
