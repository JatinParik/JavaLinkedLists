public class PrintLLInReverseOrder {

    static void displayListInReverseOrder(Node head) {
        if(head == null) return;
        displayListInReverseOrder(head.next);
        System.out.print(head.data + " ");
    }
    public static void main(String[] args) {
        Node a = new Node(1);
        Node b = new Node(2);
        Node c = new Node(3);
        Node d = new Node(4);
        Node e = new Node(5);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        System.out.print("Reverse List : ");
        displayListInReverseOrder(a);
    }

}
