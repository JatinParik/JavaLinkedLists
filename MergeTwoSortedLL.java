public class MergeTwoSortedLL {

    static void displayList(Node temp) {
        while(temp!=null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    static Node merge(Node head1, Node head2) {  //using extra space
        Node i = head1;
        Node j = head2;
        if(i==null) return j;
        else if(j==null) return i;
        Node tempHead = new Node();
        Node temp;
        if(i.data<j.data) {
            tempHead.data = i.data;
            i = i.next;
            temp = tempHead;
        }
        else {
            tempHead.data = j.data;
            j = j.next;
            temp = tempHead;
        }
        while(i!=null && j!=null) {
            if(i.data<j.data) {
                Node element = new Node(i.data);
                temp.next = element;
                temp = element;
                i = i.next;
            }
            else {
                Node element = new Node(j.data);
                temp.next = element;
                temp = element;
                j = j.next;
            }
        }
        if(i!=null) {
            temp.next = i;
        } else {
            temp.next = j;
        }
        //Traditional approach from merge sort for arrays
        // while(i!=null) {
        //     Node element = new Node(i.data);
        //     temp.next = element;
        //     temp = element;
        //     i = i.next;
        // }
        // while(j!=null) {
        //     Node element = new Node(j.data);
        //     temp.next = element;
        //     temp = element;
        //     j = j.next;
        // }
        return tempHead;
        //OR
        // Node tempHead = new Node();
        // Node temp = tempHead;
        // while(...) {
        //     .......
        // }
        // if(...) {
        //     ....
        // } else {
        //     ....
        // }
        // return tempHead.next;
    } 

    static Node merge2(Node head1, Node head2) {  //without using extra space
        Node i = head1;
        Node j = head2;
        Node temp = null;
        if(i==null) return j;
        else if(j==null) return i;
        while(i!=null && j!=null) {
            if(i.data<=j.data) {
                while(i.next!=null && i.next.data<=j.data) {
                    i = i.next;
                }
                temp = i.next;
                i.next = j;
                i = temp;
            } else {
                while(j.next!=null && j.next.data<i.data) {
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
        merge(a, p);
        Node sortedHead = merge(a, p);
        System.out.print("List - 01 : ");
        displayList(a);
        System.out.print("List - 02 : ");
        displayList(p);
        System.out.print("Merged list : ");
        displayList(sortedHead);
        Node sortedHead2 = merge2(a, p);
        System.out.print("Merged List : ");
        displayList(sortedHead2);
    }
}
