import java.util.*;

public class p46 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ll a = new ll();
        
        int y = 0;
        while (y != 1) {
            System.out.println("Enter 1 for add first, 2 for add last, 3 for delete from last, 4 for delete from front, 5 for print, 6 for end: "); 
            int x = sc.nextInt();
            switch (x) {
                case 1:
                    a.INSERT();
                    break;
                case 2:
                    a.INSEND();
                    break;
                case 3:
                    a.deleteEnd();
                    break;
                case 4:
                    a.deleteFirst();
                    break;
                case 5:
                    a.print();
                    break;
                case 6:
                    y++;
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }  
        }
        sc.close();
    }
}

class node {
    int info;
    node link;

    node(int info) {
        this.info = info;
    }
}

class ll {
    private node fr = null;
    private final Scanner sc = new Scanner(System.in);

    public void INSERT() {
        System.out.println("Enter an element to add at front:");
        int x = sc.nextInt();
        node n = new node(x);
        if (fr == null) {
            fr = n;
        } else {
            n.link = fr;
            fr = n;
        }
    }

    public void INSEND() {
        System.out.println("Enter an element to add at the end:");
        int x = sc.nextInt();
        node n = new node(x);
        if (fr == null) {
            fr = n;
        } else {
            node m = fr;
            while (m.link != null) {
                m = m.link;
            }
            m.link = n;
        }
    }

    public void deleteFirst() {
        if (fr == null) {
            System.out.println("List is empty!");
        } else {
            fr = fr.link;
        }
    }

    public void deleteEnd() {
        if (fr == null) {
            System.out.println("List is empty!");
        } else if (fr.link == null) {
            fr = null;
        } else {
            node m = fr;
            while (m.link.link != null) {
                m = m.link;
            }
            m.link = null;
        }
    }

    public void print() {
        if (fr == null) {
            System.out.println("List is empty");
        } else {
            node m = fr;
            while (m != null) {
                System.out.print(m.info + " --> ");
                m = m.link;
            }
            System.out.println("null");
        }
    }
}
