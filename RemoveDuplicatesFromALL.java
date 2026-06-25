public class RemoveDuplicatesFromALL {

    static void displayLL(Node head) {
        while(head!=null) {
            System.out.print(head.data + " ");
            head = head.next;
        }
        System.out.println();
    }

    static void removeDuplicates(Node head) {
        Node p1 = head;
        Node p2 = head;
        while(p2 != null) {
            if(p1.data != p2.data) {
                p1.next = p2;
                p1 = p2;
            } 
            p2 = p2.next;
        }
        if(p1.next!=null) p1.next = null;
    }
    public static void main(String[] args) {
        Node a = new Node(1);
        Node b = new Node(1);
        Node c = new Node(2);
        Node d = new Node(3);
        Node e = new Node(3);
        Node f = new Node(3);
        Node g = new Node(4);
        Node h = new Node(4);
        Node i = new Node(5);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        f.next = g;
        g.next = h;
        h.next = i;
        System.out.print("Initial List : ");
        displayLL(a);
        removeDuplicates(a);
        System.out.print("Modified List : ");
        displayLL(a);
    }
}
