class NodeD {
    int val;
    NodeD next;
    NodeD prev;
    NodeD(int val) {
        this.val = val;
    }
    NodeD() {}
}

public class BasicsOfDoublyLL {

    static void display(NodeD head) {
        while(head != null) {
            System.out.print(head.val + " ");
            head = head.next;
        }
        System.out.println();
    }

    static void displayReverse(NodeD tail) {
        while(tail != null) {
            System.out.print(tail.val + " ");
            tail = tail.prev;
        }
        System.out.println();
    }

    static void display2(NodeD temp) {
        if(temp == null) return;
        while(temp.prev != null) {
            temp = temp.prev;
        }
        while(temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
        System.out.println();
    }
    
    public static void main(String[] args) {
        NodeD a = new NodeD(3);
        NodeD b = new NodeD(8);
        NodeD c = new NodeD(2);
        NodeD d = new NodeD(6);
        NodeD e = new NodeD(5);
        a.next = b; 
        b.prev = a;
        b.next = c;
        c.prev = b;
        c.next = d;
        d.prev = c;
        d.next = e; 
        e.prev = d;
        display(a);
        displayReverse(e);
        display2(c);
    }
}
