import java.lang.Object;

public class neww {
    public static void main(String[] args) {
        ListNode x=new ListNode(10);
        x.next=new ListNode(20);
        int a=x+x.next;
        System.out.println(a);
    }
}
