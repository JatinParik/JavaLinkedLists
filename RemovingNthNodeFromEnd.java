public class RemovingNthNodeFromEnd {

    static void deleteNthNodeFromEnd(Node head, int n) {
        Node slow = head;
        Node fast = head;
        for(int i = 1; i<=n; i++) {
            fast = fast.next;
        }
        if(fast==null) {
            /*head = head.next; --> this will not work as head is a local
             reference variable pointing to the first element of the list so after
             this it will point to the next element but in main() the local variable
             pointing to the first element is 'a' and it will still point to the first 
             element because head = head.next only affects the local variable head not
             the local variable 'a' of main()*/
            head.data = head.next.data;
            head.next = head.next.next;
            return;
        }
        while(fast.next!=null) {
            slow = slow.next;
            fast = fast.next;
        }
        slow.next = slow.next.next;
    }

    static void displayList(Node temp) {
        System.out.print("Elements of Linked list : ");
        while(temp!=null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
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
        // Current list : 3 -> 5 -> 7 -> 9 -> 2 -> 8
        displayList(a);
        deleteNthNodeFromEnd(a, 6);
        displayList(a);
    }
}
