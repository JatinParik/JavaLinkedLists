public class CycleInALL {

    static boolean isCycle(Node head) {
        // if(head==null || head.next==null) return false;
        // Node slow = head;
        // Node fast = head.next;
        // while(slow!=fast && fast!=null && fast.next!=null) {
        //     slow = slow.next;
        //     fast = fast.next.next;
        // }
        // return fast!=null && fast.next!=null;

        // Another way : (no if() condition required to handle the edge case)
        Node slow = head;
        Node fast = head;
        while(fast!=null && fast.next!=null) {
            slow = slow.next;
            fast = fast.next.next;
            if(slow==fast) return true;
        }
        return false;
    }
    public static void main(String[] args) {
        Node a = new Node(5);
        Node b = new Node(2);
        Node c = new Node(7);
        Node d = new Node(9);
        Node e = new Node(1);
        Node f = new Node(4);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        f.next = c;
        System.out.print("Cycle in given list : " + isCycle(a));
    }
}
