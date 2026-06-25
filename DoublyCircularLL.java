public class DoublyCircularLL {
    
    static void display(NodeD head) {
        NodeD temp = head;
        do {
            System.out.print(temp.val + " ");
            temp = temp.next;
        } while(temp != head);
        System.out.println();
    }

    static void displayReverese(NodeD tail) {
        NodeD temp = tail;
        do {
            System.out.print(temp.val + " ");
            temp = temp.prev;
        } while(temp != tail);
        System.out.println();
    }

    static NodeD deleteHead(NodeD head) {
        NodeD tail = head.prev;
        head.next.prev = tail;
        tail.next = head.next;
        return head.next;
    } 
    public static void main(String[] args) {
        NodeD a = new NodeD(3);
        NodeD b = new NodeD(8);
        NodeD c = new NodeD(2);
        NodeD d = new NodeD(6);
        NodeD e = new NodeD(5);
        a.next = b; 
        a.prev = e;
        b.prev = a;
        b.next = c;
        c.prev = b;
        c.next = d;
        d.prev = c;
        d.next = e; 
        e.next = a;
        e.prev = d;
        System.out.print("Normal List : ");
        display(a);
        System.out.print("Reversed List : ");
        displayReverese(e);
        a = deleteHead(a);
        System.out.print("Normal List after deleting head : ");
        display(a);
        System.out.print("Reversed List after deleting head : ");
        displayReverese(e);
    }
}
