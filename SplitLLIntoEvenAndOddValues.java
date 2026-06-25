public class SplitLLIntoEvenAndOddValues {

    static void displayLL(Node head) {
        while(head!=null) {
            System.out.print(head.data + " ");
            head = head.next;
        }
        System.out.println();
    }

    static void splitLL(Node head) {
        Node h1 = new Node();  //will contain even values
        Node t1 = h1;
        Node h2 = new Node();  //will contain odd values
        Node t2 = h2;
        Node p = head;
        while(p!=null) {
            Node element = new Node(p.data);
            if(p.data % 2 == 0) {   
                t1.next = element;
                t1 = element;
                p = p.next;
            } else {
                t2.next = element;
                t2 = element;
                p = p.next;
            }
        }
        h1 = h1.next;
        h2 = h2.next;
        System.out.print("Even list : ");
        displayLL(h1);
        System.out.print("Odd list : ");
        displayLL(h2);
    }

    static Node splitLL2(Node head) {   //odd part of list followed by even part
        Node h1 = new Node();
        Node p1 = h1;
        Node h2 = new Node();
        Node p2 = h2;
        Node p = head;
        while(p!=null) {
            if(p.data%2!=0) {  // odd value
               p1.next = p;
               p1 = p;
            } else {  // even value
                p2.next = p;
                p2 = p;
            }
            p = p.next;
        }
        p2.next = null;
        p1.next = h2.next;
        return h1.next;
    }
    public static void main(String[] args) {
        Node a = new Node(3);
        Node b = new Node(4);
        Node c = new Node(6);
        Node d = new Node(9);
        Node e = new Node(2);
        Node f = new Node(5);
        a.next = b; 
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        splitLL(a);
        Node head = splitLL2(a);
        System.out.print("Splitted list : ");
        displayLL(head);
    }
}
