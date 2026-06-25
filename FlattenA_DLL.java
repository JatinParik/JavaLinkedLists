class NodeS {  // Doubly LL node with an extra child pointer
    int val;
    NodeS next;
    NodeS prev;
    NodeS child;
    NodeS(int val) {
        this.val = val;
    }
    NodeS() {}
}

public class FlattenA_DLL {

    static void display(NodeS head) {
        while(head != null) {
            System.out.print(head.val + " ");
            head = head.next;
        }
        System.out.println();
    }

    static NodeS flatten(NodeS head, NodeS tn) {
        NodeS t = head;
        while(t.next != null) {
            if(t.child != null) {
                NodeS tN = t.next;
                t.next = t.child;
                t.child.prev = t;
                flatten(t.child, tN); 
                t.child = null;
                t = tN;
            }
            else t = t.next;
        }
        t.next = tn;
        if(tn != null)  tn.prev = t;
        return head;
    }

    // static NodeS flatten(NodeS head, NodeS tn) {   --> wrong 
    //     NodeS t = head;
    //     while(t.next != null) {
    //         if(t.child != null) {
    //             NodeS tN = t.next;
    //             t.next = t.child;
    //             t.child.prev = t;
    //             flatten(t.child, tN);
    //         }
    //         t = t.next;   --> after flatten call ends t.next = t.child so t will be t.child not actual t.next
    //     }
    //     t.next = tn;
    //     if(tn != null)  tn.prev = t;
    //     return head;
    // }

    static NodeS flatten2(NodeS head) {
        NodeS t = head;
        while(t != null) {
            NodeS tn = t.next;
            if(t.child != null) {
                t.next = t.child;
                t.child.prev = t;
                NodeS temp = t.child;
                while(temp.next != null) {   
                    temp = temp.next;
                }
                temp.next = tn;   // temp is tail of child list
                if(tn != null) tn.prev = temp;
                t.child = null;
            }
            t = t.next;
        }
        return head;
    }

    static NodeS flatten3(NodeS head) {
        NodeS t = head;
        while(t != null) {
            if(t.child != null) {
            NodeS temp = flatten3(t.child);
            NodeS tail = temp;   //tail of flattened list
            while(tail.next != null) {
                tail = tail.next;
            }
            tail.next = t.next;
            if(t.next != null) t.next.prev = tail;
            t.next = temp;
            temp.prev = t;
            t.child = null;
            t = tail.next;
            } else t = t.next;
        }
        return head;
    }
    
    public static void main(String[] args) {
        NodeS a = new NodeS(1);
        NodeS b = new NodeS(2);
        NodeS c = new NodeS(3);
        NodeS d = new NodeS(4);
        NodeS e = new NodeS(5);
        NodeS f = new NodeS(6);
        a.next = b; 
        b.prev = a;
        b.next = c;
        c.prev = b;
        c.next = d;
        d.prev = c;
        d.next = e; 
        e.prev = d;
        e.next = f;
        f.prev = e;
        NodeS a1 = new NodeS(7);
        NodeS b1 = new NodeS(8);
        NodeS c1 = new NodeS(9);
        NodeS d1 = new NodeS(10);
        a1.next = b1;
        b1.prev = a1;
        b1.next = c1;
        c1.prev = b1;
        c1.next = d1;
        d1.prev = c1;
        NodeS a2 = new NodeS(11);
        NodeS b2 = new NodeS(12);
        a2.next = b2;
        b2.prev = a2;

        c.child = a1;
        b1.child = a2;

        display(a);
        // NodeS newHead = flatten(a, null);
        NodeS newHead = flatten3(a);
        display(newHead);
    }
}
