public class FindingLengthOfLL {

    static int lengthOfLL(Node head, int length) {  //Recursive method
        if(head==null) return length;
        return lengthOfLL(head.next, length+1);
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
        //Iterative method
        int length = 0;
        Node temp = a;
        while(temp != null) {
           length++;
           temp = temp.next;
        }
        System.out.println("Length of Linked List : " + length);
        System.out.println("Length of Linked List : " + lengthOfLL(a, 0));
    }
}
