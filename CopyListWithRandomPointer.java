class ListNode {
    int val;
    ListNode next;
    ListNode random;

    public ListNode(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}

public class CopyListWithRandomPointer {

    public ListNode copyRandomList(ListNode head) {
        ListNode tempO = head;
        ListNode newHead = new ListNode(0);
        ListNode tempN = newHead;
        while(tempO != null) {
            ListNode n = new ListNode(tempO.val);
            tempN.next = n;
            tempN = n;
            tempO = tempO.next;
        }
        newHead = newHead.next;
        tempO = head;
        tempN = newHead;
        int count;
        while(tempO != null) {
            count = 0;
            if(tempO.random != null) {
                for(ListNode i = head; i!=null; i = i.next) {
                    if(i == tempO.random) break;
                    count++;
                }
                ListNode t = newHead;
                for(int i = 0; i<count; i++) {
                    t = t.next;
                }
                tempN.random = t;
            }
            tempO = tempO.next;
            tempN = tempN.next;
        }
        return newHead;
    }

    static ListNode copyList2(ListNode head) {
        if(head == null) return null;
        ListNode newHead = new ListNode(0);
        ListNode tempN = newHead;
        ListNode tempO = head;
        while(tempO != null) {
            ListNode t = new ListNode(tempO.val);
            tempN.next = t;
            tempN = t;
            tempO = tempO.next;
        }
        newHead = newHead.next;
        ListNode pO = head;
        ListNode pN = newHead;
        while(pO != null) {
            tempO = pO.next;
            pO.next = pN;

            tempN = pN.next;
            pN.next = tempO;

            pO = tempO;
            pN = tempN;
        }
        tempO = head;
        tempN = newHead;
        while(tempN.next != null) {
            if(tempO.random != null) tempN.random = tempO.random.next;
            tempN = tempN.next.next;
            tempO = tempO.next.next;
        }
        if(tempO.random != null) tempN.random = tempO.random.next;
        pO = head;
        pN = newHead;
        while(pN.next != null) {
            pO.next = pN.next;
            pO = pO.next;

            pN.next = pO.next;
            pN = pN.next;
        }
        pO.next = null;
        return newHead;
    }

    static ListNode copyList3(ListNode head) {
        if(head == null) return null;
        ListNode newHead = new ListNode(0);
        ListNode p1 = head;
        ListNode p2 = newHead;
        while(p1 != null) {   //Deep Copy of given list
            ListNode n = new ListNode(p1.val);
            p2.next = n;
            p2 = n;
            p1 = p1.next;
        }
        newHead = newHead.next;
        ListNode t = new ListNode(0);
        while(p1 != null) {   // Linking both lists
            t.next = p1;
            p1 = p1.next;
            t = t.next;
            
            t.next = p2;
            p2 = p2.next;
            t = t.next;
        }
        p1 = head;
        p2 = newHead;
        while(p2.next != null) {    //Assigning random pointers of copied list
           if(p1.random != null) p2.random = p1.random.next;
           p1 = p2.next;
           p2 = p1.next;
        //    if(p2.next != null) p2 = p2.next.next;  (not a good way, everytime this extra condition will execute)
        }
        if(p1.random != null) p2.random = p1.random.next;
        p1 = head;
        p2 = newHead;
        while(p2.next != null) {  //Separating both lists
            p1.next = p2.next;
            p1 = p1.next;
            p2.next = p1.next;
            p2 = p2.next;
        }
        p1.next = null;
        return newHead;
    }

    public static void main(String[] args) {
        ListNode a = new ListNode(7);
        ListNode b = new ListNode(13);
        ListNode c = new ListNode(11);
        ListNode d = new ListNode(10);
        ListNode e = new ListNode(1);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        a.random = null;
        b.random = a;
        c.random = e;
        d.random = c;
        e.random = a;

    }
}