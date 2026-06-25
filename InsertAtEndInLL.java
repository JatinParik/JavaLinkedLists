public class InsertAtEndInLL {  

    // if only head is given
    static void insertAtEnd(Node head, int val) {
        Node element = new Node(val);
        Node temp = head;
        while(temp.next!=null) {
            temp = temp.next;
        }
        temp.next = element;   
    }
    static void displayList(Node temp) {
        System.out.print("Elements of Linked list : ");
        while(temp!=null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }
    public static void main(String[] args) {
        Node a = new Node(3);
        Node b = new Node(8);
        Node c = new Node(2);
        Node d = new Node(6);
        Node e = new Node(5);
        Node f = new Node(7);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        insertAtEnd(a, 9);
        displayList(a);
    }
}
