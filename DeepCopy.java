public class DeepCopy {
    
    static void displayLL(Node head) {
        while(head != null) {
            System.out.print(head.data + " ");
            head = head.next;
        }
        System.out.println();
    }

    static Node deepCopy(Node head) {
        Node tempHead = new Node();
        Node t = tempHead;
        while(head != null) {
            Node temp = new Node(head.data);
            t.next = temp;
            t = temp;
            head = head.next;
        }
        return tempHead.next;
    }
    public static void main(String[] args) {
        Node a = new Node(3);
        Node b = new Node(1);
        Node c = new Node(2);
        Node d = new Node(0);
        Node e = new Node(2);
        Node f = new Node(5);
        a.next = b; 
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f; 
        Node newHead = deepCopy(a);
        displayLL(newHead);
        displayLL(a);
    }
}
