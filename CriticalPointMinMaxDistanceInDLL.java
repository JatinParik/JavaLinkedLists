public class CriticalPointMinMaxDistanceInDLL {
    
    static int maxDistance(NodeD head) {
        NodeD p1 = head.next;
        while(p1.next != null) {
            if((p1.prev.val < p1.val && p1.val > p1.next.val) || (p1.prev.val > p1.val && p1.val < p1.next.val)) break;
            p1 = p1.next;
        }
        NodeD p2 = p1;
        NodeD p3 = p1;
        while(p2.next != null) {
            if((p2.prev.val < p2.val && p2.val > p2.next.val) || (p2.prev.val > p2.val && p2.val < p2.next.val)) p3 = p2;
            p2 = p2.next;
        }
        int maxDistance = 0;
        while(p1 != p3) {
            maxDistance++;
            p1 = p1.next;
        }
        return maxDistance;
    }

    static int minDistance(NodeD head) {
        NodeD p1 = head.next;
        while(p1.next != null) {   //first critical point
            if((p1.prev.val < p1.val && p1.val > p1.next.val) || (p1.prev.val > p1.val && p1.val < p1.next.val)) break;
            p1 = p1.next;
        }
        NodeD p2 = p1.next;
        if(p2 == null || p2.next == null) return -1;
        int minDistance = Integer.MAX_VALUE;
        int count = 0;
        while(p2.next != null) {
            while(p2.next != null) {   //next critical point
            if((p2.prev.val < p2.val && p2.val > p2.next.val) || (p2.prev.val > p2.val && p2.val < p2.next.val)) break;
            p2 = p2.next;
            }
            if(p2.next == null) break;
            while(p1 != p2) {   //distance
            count++;
            p1 = p1.next;
            }
            if(count < minDistance) minDistance = count;
            count = 0;
            p1 = p2;
            p2 = p1.next;
        }
        if(minDistance == Integer.MAX_VALUE) return -1;
        return minDistance;
    }
    public static void main(String[] args) {
        NodeD a = new NodeD(2);
        NodeD b = new NodeD(3);
        NodeD c = new NodeD(1);
        NodeD d = new NodeD(0);
        NodeD e = new NodeD(6);
        NodeD f = new NodeD(5);
        NodeD g = new NodeD(12);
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
        f.next = g;
        g.prev = f;
        System.out.println(minDistance(a));
    }
}
