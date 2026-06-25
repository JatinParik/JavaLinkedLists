public class PalindromeInDLL {
    
    static boolean isPalindrome(NodeD head) {
        if(head==null) return true;
        NodeD temp = head;
        while(temp.next != null) {
            temp = temp.next;
        }
        while(temp != head && temp.next != head) {
            if(temp.val != head.val) return false;
            head = head.next;
            temp = temp.prev;
        }
        return true;
    }
    public static void main(String[] args) {
        NodeD a = new NodeD(3);
        NodeD b = new NodeD(8);
        NodeD c = new NodeD(2);
        NodeD d = new NodeD(8);
        NodeD e = new NodeD(3);
        a.next = b; 
        b.prev = a;
        b.next = c;
        c.prev = b;
        c.next = d;
        d.prev = c;
        d.next = e; 
        e.prev = d;
        if(isPalindrome(a)) System.out.println("Yes given list is Palindrome");
        else System.out.println("No given list is not Palindrome");
    }
}
