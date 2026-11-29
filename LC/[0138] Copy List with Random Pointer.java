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
    Map<Node, Node> oldToNew = new HashMap<>();
    private Node dfs(Node node){
        if(node==null) return node;
        if(oldToNew.containsKey(node)) return oldToNew.get(node);
        oldToNew.put(node, new Node(node.val));
        oldToNew.get(node).next=dfs(node.next);
        oldToNew.get(node).random=dfs(node.random);
        return oldToNew.get(node);
    }
    public Node copyRandomList(Node head) {
        if(head == null) return head;
        dfs(head);
        return oldToNew.get(head);
        
    }
}