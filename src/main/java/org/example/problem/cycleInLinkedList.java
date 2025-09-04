package org.example.problem;

import org.example.problem.helper.LinkedNode;

public class cycleInLinkedList implements irunner{
    public boolean detectCycle(LinkedNode linkedNode){
        LinkedNode fast = linkedNode;
        LinkedNode slow = linkedNode;
        while(fast != null && fast.next != null){
            fast = fast.next.next;
            slow = slow.next;
            if (slow == fast) {
                return true;
            }
        }
        return false;
    }

    @Override
    public void runner() {
        LinkedNode node1 = new LinkedNode(1);
        LinkedNode node2 = new LinkedNode(2);
        node1.next = node2;
        LinkedNode node3 = new LinkedNode(3);
        node2.next = node3;
        LinkedNode node4 = new LinkedNode(4);
        node3.next = node4;
        LinkedNode node5 = new LinkedNode(5);
        node4.next = node5;
        node5.next = node4;
        System.out.println(detectCycle(node1));
    }
}
