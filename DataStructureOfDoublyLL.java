class LinkedLists {
    NodeD head;
    NodeD tail;
    private int size;
    void add(int val) {
        NodeD temp = new NodeD(val);
        if(head == null) {
            head = temp;
            tail = temp;
        }
        else {
            temp.prev = tail;
            tail.next = temp;
            tail = temp;
        }
        size++;
    }
    int get(int idx) {
        if(idx>size-1 || idx<0) {
            System.out.println("Enter a valid index");
            return -1;
        }
        NodeD temp = head;
        for(int i = 0; i<idx; i++) {
            temp = temp.next;
        }
        return temp.val;
    }
    int size() {
        return size;
    }
    void displayList() {
        NodeD temp = head;
        while(temp != tail.next) {   //tail.next to check error if there is any
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
        System.out.println();
    }
    void displayReverse() {
        NodeD temp = tail;
        while(temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.prev;
        }
        System.out.println();
    }
    void insertAtBeginning(int val) {
        if(head == null) {
            add(val);
            return;
        }
        NodeD temp = new NodeD(val);
        temp.next = head;
        head.prev = temp;
        head = temp;
        size++;
    }           
    void insertAtIndex(int val, int idx) {
        if(idx==size) {
            add(val);
            return;
        } else if(idx==0) {
            insertAtBeginning(val);
            return;
        }
        NodeD temp1 = new NodeD(val);
        NodeD temp2 = head;
        // for(int i = 0; i<idx; i++) {
        //     temp2 = temp2.next;
        // }
        // temp1.prev = temp2.prev;
        // temp1.next = temp2;
        // temp2.prev.next = temp1;
        // temp2.prev = temp1;
        for(int i = 0; i<idx-1; i++) {
            temp2 = temp2.next;
        }
        temp1.next = temp2.next;
        temp1.prev = temp2;
        temp1.next.prev = temp1;
        temp1.prev.next = temp1;
        size++;
    }
    void deleteAt(int idx) {
        if(idx==0) {
            head = head.next;
            head.prev = null;
            size--;
            return;
        } else if(idx==size-1) {
            tail = tail.prev;
            tail.next = null;
            size--;
            return;
        }
        NodeD temp = head;
        for(int i = 0; i<idx; i++) {
            temp = temp.next;
        }
        temp.prev.next = temp.next;
        temp.next.prev = temp.prev;
        temp.next = temp.prev = null;
        size--;
    }
} 

public class DataStructureOfDoublyLL {
    
    public static void main(String[] args) {
        LinkedLists l = new LinkedLists();
        l.add(4);
        l.add(2);
        l.add(3);
        l.add(9);
        l.insertAtIndex(7, 3);
        l.insertAtBeginning(7);
        l.displayList();
        l.deleteAt(4);
        l.displayList();
        l.displayReverse();
        System.out.println(l.get(l.size()-1));
    }
}
