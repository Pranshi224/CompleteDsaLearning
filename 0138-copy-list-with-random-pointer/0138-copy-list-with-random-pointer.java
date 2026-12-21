/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if (head == null) {
            return null;
        }

        // 1. Insert copied nodes right after each original node
        Node curr = head;
        while (curr != null) {
            Node copy = new Node(curr.val);
            copy.next = curr.next;
            curr.next = copy;
            curr = copy.next;
        }

        // 2. Set random pointers for copied nodes
        curr = head;
        while (curr != null) {
            if (curr.random != null) {
                curr.next.random = curr.random.next;
            }
            curr = curr.next.next;
        }

        // 3. Separate original and copied lists
        Node dummy = new Node(0);
        Node copyTail = dummy;
        curr = head;

        while (curr != null) {
            Node copy = curr.next;
            Node nextOrig = copy.next;

            copyTail.next = copy;
            copyTail = copy;

            curr.next = nextOrig;
            curr = nextOrig;
        }

        return dummy.next;
    }
}