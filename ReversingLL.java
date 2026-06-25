public class ReversingLL {
    
    //For high level thinking in recursion : Know what your method is performing

    static void displayLL(Node head) {
        while(head!=null) {
            System.out.print(head.data + " ");
            head = head.next;
        }
        System.out.println();
    }

    static void displayReverse(Node head) {
        if(head==null) return;
        displayReverse(head.next);
        System.out.print(head.data + " ");
    }

    static Node reverseList(Node head, Node p) {  //Using Recursion
        if(head == null) return p; //Base Case
        //Self Work
        Node temp = head.next;
        head.next = p;
        Node newHead = reverseList(temp, head);   //Recursive Work 
        return newHead;
    }

    static Node reverseList2(Node curr, Node next) {  //Using Recursion
        if(next==null) return curr;  //Base Case
        Node newHead = reverseList2(next, next.next);  //Recursive work
        next.next = curr;  //Self work
        return newHead;
    }

    static Node reverseList3(Node head) {  //Using Recursion (Reversing list from head to tail)
        if(head==null || head.next==null) return head;  //Base case
        Node newHead = reverseList3(head.next);  //Recursive Work
        //Self Work
        head.next.next = head;  
        head.next =  null;
        return newHead;
    }

    static Node reverseList4(Node head) {   //Using iteration
        Node prev = null;
        while(head != null) {
            Node temp = head.next;
            head.next = prev;
            prev = head;
            head = temp;
        }
        return prev;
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
        System.out.print("Initial List : ");
        displayLL(a);
        // Node newHead = reverseList(a, null);
        // Node newHead = reverseList2(null, a);
        // Node newHead = reverseList3(a);
        Node newHead = reverseList4(a);
        System.out.print("Reversed List : ");
        displayLL(newHead);
    }
}
