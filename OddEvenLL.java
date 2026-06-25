public class OddEvenLL {
    
    static void displayLL(Node head) {
        while(head != null) {
            System.out.print(head.data + " ");
            head = head.next;
        }
        System.out.println();
    }

    static Node oddEvenList(Node head) {
        if(head == null) return head;
        Node h1 = head;
        Node h2 = head.next;
        Node t1 = h1;
        Node t2 = h2;
        while(t2 != null && t2.next != null) {
            t1.next = t1.next.next;
            t2.next = t2.next.next;
            t1 = t1.next;
            t2 = t2.next;
        }
        t1.next = h2;
        return h1;
    }

    static Node oddEvenList2(Node head) {
        Node heado = new Node(0);
        Node heade = new Node(0);
        Node tempe = heade;
        Node tempo = heado;
        Node temp = head;
        while(temp!=null && temp.next!=null) {
            tempo.next = temp;
            temp = temp.next;

            tempe.next = temp;
            temp = temp.next;
            
            tempo = tempo.next;
            tempe = tempe.next;
        }
        if(temp != null) {
            tempo.next = temp;
            tempe.next = null;
            tempo = tempo.next;
        }
        tempo.next = heade.next;
        return heado.next;
    }

    static Node oddEvenList3(Node head) {
        Node heado = new Node(0);
        Node heade = new Node(0);
        Node tempe = heade;
        Node tempo = heado;
        Node temp = head;
        while(temp!=null) {
            tempo.next = temp;
            temp = temp.next;

            tempe.next = temp;
            if(temp!=null) temp = temp.next;

            tempo = tempo.next;
            tempe = tempe.next;
        }
        tempo.next = heade.next;
        return heado.next;
    }

    public static void main(String[] args) {
        Node a = new Node(3);
        Node b = new Node(1);
        Node c = new Node(2);
        Node d = new Node(0);
        Node e = new Node(2);
        Node f = new Node(5);
        a.next = b; 
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;  
        System.out.print("Original List : ");
        displayLL(a);
        Node head = oddEvenList(a);
        System.out.print("Odd Even List : ");
        displayLL(head);
    }
}
