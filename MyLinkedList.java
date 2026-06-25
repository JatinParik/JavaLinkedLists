class LinkedListCheck {
    Node head;
    Node tail;
    private int size;
    void add(int data) {
        Node element = new Node(data);
        if(head==null) {  //if the list is empty
           head = element;
        } else {
           tail.next = element;
        }
        tail = element;
        size++;
    }
    int get(int idx) {
        Node temp = head;
        for(int i = 1; i<=idx; i++) {
            temp = temp.next;
        }
        return temp.data;
    }
    void insertAt(int data, int idx) {
        Node element = new Node(data);
        Node temp = head;
        if(idx==size) {
            add(data);
            return;
        } else if(idx==0) {
            insertAtBeginning(data);
            return;
        }
        for(int i = 1; i<=idx-1; i++) {
            temp = temp.next;
        }
        element.next = temp.next;
        temp.next = element;
        size++;
    }
    void insertAtBeginning(int data) {
        Node element = new Node(data);
        if(head == null) {
            head = tail = element;
            size++;
            return;
        }
        element.next = head;
        head = element;
        size++;
    }
    void deleteAt(int idx) {
        Node temp = head;
        if(idx==0) {
            head = head.next;
            size--;
            return;
        }
        for(int i = 1; i<=idx-1; i++) {
            temp = temp.next;
        }
        temp.next = temp.next.next;
        if(idx==size-1) tail = temp;
        size--;
    }
    int size() {
        return size;
    }
    void displayList() {
        Node temp = head;
        System.out.print("Linked list : ");
        while(temp!=null) {
           System.out.print(temp.data + " ");
           temp = temp.next;
        }
        System.out.println();
    }
}

public class MyLinkedList {
   public static void main(String[] args) {
    LinkedListCheck l = new LinkedListCheck();
    l.add(7);  // 7
    l.insertAtBeginning(2); // 2 7
    l.displayList();
    l.insertAt(5, 0); // 5 2 7
    l.displayList();
    l.add(9);  // 5 2 7 9
    l.displayList();
    l.insertAt(6, 2);  // 5 2 6 7 9
    l.displayList();
    l.insertAt(3, l.size());  // 5 2 6 7 9 3
    l.displayList();
    System.out.println("Size of list : " + l.size());
    l.deleteAt(2);  // 5 2 7 9 3
    l.deleteAt(0);  // 2 7 9 3
    l.deleteAt(l.size()-1);  // 2 7 9
    l.displayList();
    System.out.println("Size of list : " + l.size());
   }
    
}
