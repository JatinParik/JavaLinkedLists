public class NthNodeFromEnd {

    static int sizeOfList(Node head) {
        int count = 0;
        while(head!=null) {
            count++;
            head = head.next;
        }
        return count;
    }

    static Node nthNodeFromEnd(Node head, int n) {
        int length = sizeOfList(head);
        if(n>length || n<=0) {
            return new Node();
        }
        int idx = length-n;
        Node temp = head;
        for(int i = 1; i<=idx; i++) {
            temp = temp.next;
        }
        return temp;
    }
    
    //In one traversal 
    static Node nthNodeFromEnd2(Node head, int n) {
        Node fast = head;
        Node slow = head;
        for(int i = 1; i<=n; i++) {
            fast = fast.next;
        }
        //Gap between temp and head is n 
        while(fast!=null) {
            fast = fast.next;
            slow = slow.next;
        }
        //when fast reached null, slo will reach to some node
        //as we know slow is behind fast by nth position
        //therefore if fast is null then slow is nth node from end
        return slow;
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
        Node x = nthNodeFromEnd(a,3);
        Node y = nthNodeFromEnd2(a, 3);
        System.out.println("Value of nth node from end : " + x.data);
        System.out.println("Value of nth node from end : " + y.data);
    }
}
