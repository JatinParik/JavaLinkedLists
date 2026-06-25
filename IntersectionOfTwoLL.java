public class IntersectionOfTwoLL {

    static int size(Node head) {
        int size = 0;
        while(head!=null) {
            size++;
            head = head.next;
        }
        return size;
    }

    static Node intersectionOfLL(Node head1, Node head2) {  //T.C -> O(n2)
        Node temp1 = head1;
        Node temp2 = head2;
        while(temp2 != null) {
            while(temp1 != null) {
                if(temp2==temp1) {
                    return temp1;
                }
                temp1 = temp1.next;
            }
            temp2 = temp2.next;
            temp1 = head1;
        }
        return temp2;
    }

    //Another approach --> T.C = O(m+n), m and n are size of lists
    static Node intersectionOfLL2(Node head1, Node head2) {
        int l1 = size(head1);
        int l2 = size(head2);
        if(l1<l2) {
            Node temp = head1;
            head1 = head2;
            head2 = temp;
        }
        int diff = Math.abs(l1-l2);
        for(int i = 1; i<=diff; i++) {
            head1 = head1.next;
        }
        while(head1!=null) {
            if(head1==head2) return head1;
            head1 = head1.next;
            head2 = head2.next;
        }
        return head1;
    }

    static void displayList(Node temp) {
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
        // List-01 : 3 -> 5 -> 7 -> 9 -> 2 -> 8
        System.out.print("List-01 : ");
        displayList(a);
        Node p = new Node(90);
        Node q = new Node(4);
        p.next = q;
        q.next = d;
        // List-02 : 90 -> 4 -> 9 -> 2 -> 8
        System.out.print("List-02 : ");
        displayList(p);
        Node common = intersectionOfLL(a, p);
        System.out.print("Intersection of lists : ");
        displayList(common);
        Node commNode = intersectionOfLL2(a, p);
        System.out.print("Intersection of lists : ");
        displayList(commNode);
    }
}
