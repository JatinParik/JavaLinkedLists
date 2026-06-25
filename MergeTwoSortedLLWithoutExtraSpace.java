public class MergeTwoSortedLLWithoutExtraSpace {

    static void displayList(Node temp) {
        while(temp!=null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    static Node merge(Node head1, Node head2) {  //without using extra space
        Node i = head1;
        Node j = head2;
        Node temp = null;
        if(i==null) return j;
        else if(j==null) return i;
        while(i!=null && j!=null) {
            if(i.data<j.data) {
                while(i.next!=null && i.next.data<=j.data) {
                    i = i.next;
                }
                temp = i.next;
                i.next = j;
                i = temp;
            } else {
                while(j.next!=null && j.next.data<=i.data) {
                    j = j.next;
                }
                temp = j.next;
                j.next = i;
                j = temp;
            }
        }
        if(head1.data < head2.data) return head1;
        else return head2;
    }

    static Node merge2(Node head1, Node head2) {
        Node p1 = head1; 
        Node p2 = head2;
        Node tempHead = new Node();
        Node temp = tempHead;
        while(p1!=null && p2!=null) {
            if(p1.data<p2.data) {
                temp.next = p1;
                temp = p1;
                p1 = p1.next;
            } else {
                temp.next = p2;
                temp = p2;
                p2 = p2.next;
            }
        }
        if(p1==null)  temp.next = p2;
        else  temp.next = p1;
        return tempHead.next;
    }
    public static void main(String[] args) {
        Node a = new Node(3);
        Node b = new Node(8);
        Node c = new Node(11);
        Node d = new Node(14);
        a.next = b;
        b.next = c;
        c.next = d;
        Node p = new Node(2);
        Node q = new Node(5);
        Node r = new Node(17);
        p.next = q;
        q.next = r;
        System.out.print("List - 01 : ");
        displayList(a);
        System.out.print("List - 02 : ");
        displayList(p);
        Node sortedHead2 = merge2(a, p);
        System.out.print("Merged List : ");
        displayList(sortedHead2);
    }
}
