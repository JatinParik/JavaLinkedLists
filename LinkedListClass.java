class LinkedList {
    Node head;
    Node tail;
    private int size;  // size of list should not be modified outside the class
    void add(int data) {
        Node element = new Node(data);
        if(head==null) {    //list is empty
            head = element;    //can also write : head = tail = element
        } else {
            tail.next = element;    
        }
        tail = element;
        size++;
    }
    int get(int idx) {
        if(idx<0 || idx>size) {
            System.out.println("Enter a valid index");
            return -1;
        }
        Node temp = head;
        for(int i = 0; i<idx; i++) {
            temp = temp.next;
        }
        return temp.data;
    }
    void printList() {
        Node temp = head;
        while(temp!=null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }
    int size() {
        return size;
    }
    void insertAtBeginning(int data) {  // Take care of empty list case
        Node element = new Node(data);
        if(head==null) {
            tail = element;  //OR we can just do : add(data) 
        } else {
            element.next = head;
        }
        head = element;
        size++;
    }
    void insertAt(int val, int idx) {  // Take care of edge cases
        Node element = new Node(val);
        if(idx==0) {
            insertAtBeginning(val);
            return;
        } else if(idx==size) {
            add(val);
            return;
        } else if(idx<0 || idx>size) {
            System.out.println("Enter a valid index");
            return;
        }
        Node temp = head;
        for(int i = 1; i<=idx-1; i++) {
            temp = temp.next;
        }
        element.next = temp.next;
        temp.next = element; 
        size++;
    }
    void deleteAt(int idx) {
        if(idx==0) {
            head = head.next;
        } else {
            Node temp = head;
            for(int i = 1; i<=idx-1; i++) {
                temp = temp.next;
            }
            temp.next = temp.next.next;
            if(idx==size-1) tail = temp; //tail will change when we delete last element
        }  
        size--;
    }
}

// class LinkedList2 {
//     Node head = new Node();  //have to initialize both head and head and tail so that they can be linked easily and any new upcoming element can also get linked easily
//     Node tail = new Node();
//     int count;
//     void head(int data) {
//         head.data = data;
//         head.next = tail;
//         count++;
//     }
//     void tail(int data) {
//         tail.data = data;
//         count++;
//     }
//     void add(int data) {
//         Node element = new Node(data);
//         tail.next = element;
//         tail = element;
//         count++;
//     }
//     int get(int idx) {
//         Node temp = head;
//         for(int i = 0; i<idx; i++) {
//             temp = temp.next;
//         }
//         return temp.data;
//     }
//     void printList() {
//         Node temp = head;
//         for(int i = 1; i<=count; i++) {
//             System.out.print(temp.data + " ");
//             temp = temp.next;
//         }
//         System.out.println();
//         // while(temp!=null) {   ---> this will print two zeroes even if the size of the list is zero and prints an extra zero if there is only one element i.e only head 
//         //     System.out.print(temp.data);
//         //     temp = temp.next;
//         // }
//     }
//     int size() {
//         return count;
//     }
// }

public class LinkedListClass {
    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        ll.add(1);
        ll.add(2);
        ll.add(3);
        ll.add(4);
        ll.add(5);
        System.out.print("Linked list : ");
        for(int i = 0; i<ll.size(); i++) {
            System.out.print(ll.get(i) + " ");
        }
        System.out.print("\nLinked list : ");
        ll.printList();
        System.out.println("Size of list : " + ll.size());
        // LinkedList2 l = new LinkedList2();
        // l.head(5);
        // l.tail(7);
        // l.add(9);
        // l.add(11);
        // for(int i = 0; i<l.size(); i++) {
        //     System.out.print(l.get(i) + " ");
        // }
        // System.out.println();
        // l.printList();
        // System.out.println(l.size());
        ll.insertAtBeginning(0);
        System.out.print("Linked list : ");
        ll.printList();
        System.out.print("Size of list : ");
        System.out.println(ll.size());
        //Current ll : 0 -> 1 -> 2 -> 3 -> 4 -> 5 
        ll.insertAt(7, 3);  // 0 -> 1 -> 2 -> 7 -> 3 -> 4 -> 5
        System.out.print("Linked list : ");
        ll.printList();
        ll.insertAt(10, 0);  // 10 -> 0 -> 1 -> 2 -> 7 -> 3 -> 4 -> 5
        System.out.print("Linked list : ");
        ll.printList();
        ll.insertAt(17, ll.size()); // 10 -> 0 -> 1 -> 2 -> 7 -> 3 -> 4 -> 5 -> 17
        System.out.print("Linked list : ");
        ll.printList();
        ll.deleteAt(1);
        ll.deleteAt(0);
        ll.deleteAt(ll.size()-1);
        System.out.print("Linked list : ");
        ll.printList();
        System.out.println("Data at tail : " + ll.tail.data);
    }
}
 