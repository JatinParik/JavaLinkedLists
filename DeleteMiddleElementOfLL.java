public class DeleteMiddleElementOfLL {

    static void displayList(Node temp) {
        while(temp!=null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    static Node deleteMiddleElement(Node head) {
        if(head.next == null) {
            return null;
        }
        Node slow = head;
        Node fast = head;
        while(fast.next.next != null && fast.next.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        slow.next = slow.next.next;
        return head;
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
        System.out.print("Intial list : ");
        displayList(a);
        a = deleteMiddleElement(a);
        System.out.print("After list : ");
        displayList(a);
    }
}
