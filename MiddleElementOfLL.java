public class MiddleElementOfLL {

    static Node middleElement(Node head) {
        Node slow = head;
        Node fast = head;
        while(fast!=null && fast.next!=null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }
    public static void main(String[] args) {
        Node a = new Node(3);
        Node b = new Node(5);
        Node c = new Node(7);
        Node d = new Node(9);
        Node e = new Node(2);
        Node f = new Node(8);
        a.next = b; 
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        // List-01 : 3 -> 5 -> 7 -> 9 -> 2 -> 8
        Node middle = middleElement(a);
        System.out.println(middle.data);
    }
}
