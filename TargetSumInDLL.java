public class TargetSumInDLL {
    
    static void targetSum(NodeD head, int target) {
        NodeD tail = head;
        while(tail.next != null) {
            tail = tail.next; 
        }
        NodeD p1 = head, p2 = tail;
        while(p1.val < p2.val) {
            if(p1.val + p2.val == target) {
                System.out.println("Target is sum of nodes : " + p1.val + " & " + p2.val);
                return;
            }
            else if(p1.val + p2.val < target) p1 = p1.next;
            else p2 = p2.prev;
         }
        System.out.println("No such nodes are present");
    }
    public static void main(String[] args) {  
        //Non decreasing list
        NodeD a = new NodeD(3);
        NodeD b = new NodeD(8);
        NodeD c = new NodeD(10);
        NodeD d = new NodeD(12);
        NodeD e = new NodeD(13);
        a.next = b; 
        b.prev = a;
        b.next = c;
        c.prev = b;
        c.next = d;
        d.prev = c;
        d.next = e; 
        e.prev = d;
        targetSum(a, 18);
    }
}
