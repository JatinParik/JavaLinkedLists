public class CheckA_ListIsPalindrome {
    
    static Node reverseList(Node head) {   //New List
        Node prev = null;
        while(head != null) {
            Node temp = new Node(head.data);
            temp.next = prev;
            prev = temp;
            head = head.next;
        }
        return prev;
    }

    static boolean isPalindrome(Node head) {   //Consumes extra space... Space complexity O(n)
        Node newHead = reverseList(head);
        while(head != null) {
            if(head.data != newHead.data) return false;
            head = head.next;
            newHead = newHead.next;
        }
        return true;
    }

    static boolean isPalindrome2(Node head) {   // Inplace algorithm...... Space complexity O(1)
        Node s = head;
        Node f = head;
        while(f!=null && f.next!=null) {
            s = s.next;
            f = f.next.next;
        }
        Node prev = null;
        while(s != null) {
            Node temp = s.next;
            s.next = prev;
            prev = s;
            s = temp;
        }
        s = head;
        f = prev;
        while(s!=null && f!=null) {
            if(s.data != f.data) return false;
            s = s.next;
            f = f.next;
        }
        return true;
    }

    public static void main(String[] args) {
        Node a = new Node(3);
        Node b = new Node(4);
        Node c = new Node(2);
        Node d = new Node(4);
        Node e = new Node(3);
        a.next = b;
        b.next = c;
        c.next = d;
        d.next = e;
        boolean result = isPalindrome2(a);
        if(result) System.out.println("List is Palindrome");
        else System.out.println("List is not Palindrome");
    }
}
