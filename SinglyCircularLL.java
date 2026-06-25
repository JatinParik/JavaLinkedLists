public class SinglyCircularLL {
    
    static void display(Node head) {
        if(head == null) return;
        Node temp = head;
        do {
            System.out.print(temp.data + " ");
            temp = temp.next;
        } while(temp != head);
        System.out.println();
    }

    static Node deleteHead(Node head) {
        Node temp = head;
        while(temp.next != head) {
            temp = temp.next;
        }
        temp.next = head.next;
        Node newHead = temp.next;
        return newHead;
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
        e.next = a;
        display(a);
        a = deleteHead(a);
        display(a);
    }
}
