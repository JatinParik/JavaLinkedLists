public class CycleNodeOfLL {

    static int cycleLength(Node head) {  //length of cycle
        Node slow = head;
        Node fast = head;
        Node temp = null;
        int size = 1;
        while(fast!=null && fast.next!=null) {
            slow = slow.next;
            fast = fast.next.next;
            if(slow==fast) {
                temp = slow.next;
                break;
            }
        }
        if(temp==null) return 0;
        while(temp!=slow) {
            size++;
            temp = temp.next;
        }
        return size;
    }

    static Node cyclicNode(Node head) {  
        Node slow = head;
        Node fast = head;
        int size = cycleLength(head);
        if(size==0) return null;
        for(int i = 1; i<=size; i++) {
            fast = fast.next;
        }
        while(slow!=fast) {
            slow = slow.next;
            fast = fast.next;
        }
        return slow;
    }

    static Node cyclicNode2(Node head) {
        Node slow = head;
        Node fast = head;
        boolean flag = true; //assuming given list is non cyclic 
        while(fast!=null && fast.next!=null) {
            slow = slow.next;
            fast = fast.next.next;
            if(slow==fast) {
                flag = false;  //given list is cyclic 
                break;
            }
        }
        if(flag) return null;
        Node temp = head;
        while(temp!=slow) {
            temp = temp.next;
            slow = slow.next;
        }
        return temp;
    }
    public static void main(String[] args) {
        Node a = new Node(5);
        Node b = new Node(2);
        Node c = new Node(7);
        Node d = new Node(9);
        Node e = new Node(1);
        Node f = new Node(4);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        f.next = c;
        Node cyclic = cyclicNode(a);
        System.out.println("Cyclic node : " + cyclic.data);
        cyclic = cyclicNode2(a);
        System.out.println("Cyclic node : " + cyclic.data);
    }
}
