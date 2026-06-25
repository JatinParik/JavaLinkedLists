class Node {
    int data;
    Node next; // static Node n = new Node(5);  -> an object that belongs to a class
    //Node n = new Node(3); -> this will create infinite objects and leads to error
    //Node next; -> basically a reference variable that stores the reference of Node datatype or Node variables or Node objects
    Node(int data) {
        this.data = data;
    }
    Node() {}
}

public class BasicsOfLL {

    static void displayList(Node temp) {
        System.out.print("\nElements of Linked list : ");
        while(temp!=null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
    }

    static void displayListUsingRecursion(Node temp) {
        if(temp==null) return;
        System.out.print(temp.data + " ");
        displayListUsingRecursion(temp.next);
    }
    public static void main(String[] args) {
        Node a = new Node(5);
        // int a = 4;  -> error... as there is already a variable 'a' in stack that is pointing to the 'a' object
        Node b = new Node(6);
        Node c = new Node(3);
        Node d = new Node(2);
        Node e = new Node(7);
        // a, b, c, d, e -> all are separate objects (not linked with each other)
        System.out.println(a.next);  // a.next is an object wrapped inside 'a' but not pointing to a location yet therefore it prints null
        a.next = b;  // now a.next is pointing to the object 'b' (a and b are now linked)
        b.next = c;  // now b.next is pointing to the object 'c' (b and c are now linked)
        c.next = d;  // now c.next is pointing to the object 'd' (c and d are now linked)
        d.next = e;  // now d.next is pointing to the object 'e' (d and e are now linked)
        // a, b, c, d, e  -> all are now linked
        System.out.println(a.next.next.data);  //a.next -> b , a.next.next -> b.next -> c
        // Insertion of a new element in Linked List
        Node f = new Node(10);
        a.next = f;
        f.next = b;
        //Printing Linked List using first element only (manually)
        System.out.print("Elements of Linked List : ");
        System.out.print(a.data + " ");
        System.out.print(a.next.data + " ");
        System.out.print(a.next.next.data + " ");
        System.out.print(a.next.next.next.data + " ");
        System.out.print(a.next.next.next.next.data + " ");
        System.out.print(a.next.next.next.next.next.data + "\n");
        //Printing Linked List using loops
        System.out.print("Elements of Linked List : ");
        Node n = a;
        for(int i = 0; i<6; i++) {
            System.out.print(n.data + " ");
            n = n.next;
        }
        System.out.print("\nElements of Linked List : ");
        Node temp = a;
        while(temp!=null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        displayList(a);
        System.out.print("\nElements of Linked List : ");
        displayListUsingRecursion(a);
    }

}