package org.example.problem;

import org.example.problem.helper.LinkedNode;



public class reverseLinkedList implements irunner{
    public LinkedNode reverseList(LinkedNode list){
        LinkedNode node = null;
        while(list != null ){
            LinkedNode next = list.next;
            list.next = node;
            node =  list;
            list = next;
        }
        return node;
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
        LinkedNode node6 = new LinkedNode(6);
        node5.next = node6;
        LinkedNode node7 = new LinkedNode(7);
        node6.next = node7;

        reverseLinkedList rm = new reverseLinkedList();
        LinkedNode res = rm.reverseList(node1);
        System.out.println(node1);
    }
}
