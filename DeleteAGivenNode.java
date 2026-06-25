public class DeleteAGivenNode {

    //Given that the x node is not the last node of the list
    static void deleteNode(Node x) {
        //Brute force approach
        // while(x.next.next != null) {
        //     x.data = x.next.data;
        //     x = x.next;
        // }
        // // x -> second last element of list
        // x.data = x.next.data;
        // x.next = null;

        //Optimised approach
        x.data = x.next.data;
        x.next = x.next.next;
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
        deleteNode(d);  // 3 -> 5 -> 7 -> 2 -> 8
        displayList(a);
    }
}
