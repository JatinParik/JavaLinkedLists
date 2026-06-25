public class MaximumTwinSum {  //List can only be of even length

    static int size(Node head) {
        int count = 0;
        while(head!=null) {
            count++;
            head = head.next;
        }
        return count;
    }

    static int maxTwinSum(Node head) {
        Node slow = head;
        Node fast = head;
        int l = size(head);
        for(int i = 1; i<=(l/2); i++) {
            for(int j = 1; j<=i; j++) {
                fast = fast.next;
            }
            while(fast!=null) {
                slow = slow.next;
                fast = fast.next;
            }
            Node temp = head;
            for(int j = 1; j<i; j++) {
                temp = temp.next;
            }
            temp.data = temp.data + slow.data;
            fast = head;
            slow = head;
        }
        Node max = head;
        Node temp = head;
        for(int i = 1; i<=(l/2); i++) {
            if(temp.data<temp.next.data) {
                max = temp.next;
            }
            temp = temp.next;
        }
        return max.data;
    }

    static int maxTwinSum2(Node head) {
        if(head==null) return -1;
        Node s = head;
        Node f = head;
        while(f!=null) {
            s = s.next;
            f = f.next.next;
        }
        Node prev = null;
        while(s!=null) {
            Node temp = s.next;
            s.next = prev;
            prev = s;
            s = temp;
        }
        s = head;
        f = prev;
        int max = s.data + f.data;
        while(f!=null) {
            if(max < s.data + f.data) {
                max = s.data + f.data;
            }
            s = s.next;
            f = f.next;
        }
        return max;
    }
    public static void main(String[] args) {
        Node a = new Node(3);
        Node b = new Node(1);
        Node c = new Node(2);
        Node d = new Node(0);
        Node e = new Node(2);
        Node f = new Node(5);
        a.next = b; 
        b.next = c;
        c.next = d;
        d.next = e;
        e.next = f;
        int result = maxTwinSum2(a);
        System.out.println(result);
    }
}
