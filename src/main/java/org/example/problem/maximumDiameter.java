package org.example.problem;


import org.example.problem.helper.TreeNode;

import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;

/*
             A
           /   \
         B       C
       /   \       \
     D       E       F
    /         \       /
   G           H     I

 */
public class maximumDiameter implements irunner {
    int max = 0;
    TreeNode leftNode, rightNode;
    PriorityQueue<Map.Entry<Integer, Integer>> queue =
            new PriorityQueue<>(Map.Entry.comparingByKey());
    PriorityQueue<Map.Entry<Integer, Integer>> queuue2 = new PriorityQueue( Collections.reverseOrder(Map.Entry.comparingByKey()));

    public int maximum(TreeNode treeNode){
        if(treeNode == null)
            return 0;
        compututeDepth(treeNode);
        return max;
    }
    private NodeInfo compututeDepth(TreeNode treeNode){
        if (treeNode == null) return null;

        NodeInfo leftInfo = compututeDepth(treeNode.left);
        NodeInfo rightInfo = compututeDepth(treeNode.right);

        int leftDepth = (leftInfo == null) ? 0 : leftInfo.depth;
        int rightDepth = (rightInfo == null) ? 0 : rightInfo.depth;
        int currentDiameter = leftDepth + rightDepth;
        if(currentDiameter > max){
           max = currentDiameter;
            leftNode = (leftInfo == null) ? treeNode : leftInfo.node;
            rightNode = (rightInfo == null) ? treeNode : rightInfo.node;
        }

        if(leftDepth > rightDepth){
            return new NodeInfo(leftInfo.node, leftDepth + 1);
        }else if(rightDepth > leftDepth){
            return new NodeInfo(rightInfo.node, rightDepth + 1);
        }else{
            return new NodeInfo(treeNode , leftDepth + 1);
        }

    }
    class NodeInfo{
        public TreeNode node;
        public int depth;
        public NodeInfo(TreeNode node , int depth)
        {
            this.node = node;
            this.depth = depth;
        }

    }

    @Override
    public void runner(){
        TreeNode A = new TreeNode(1);
        TreeNode B = new TreeNode(2);
        TreeNode C = new TreeNode(3);
        TreeNode D = new TreeNode(4);
        TreeNode E = new TreeNode(5);
        TreeNode F = new TreeNode(6);
        TreeNode G = new TreeNode(7);
        TreeNode H = new TreeNode(8);
        TreeNode I = new TreeNode(9);

        // Build the tree
        A.left = B;
        A.right = C;

        B.left = D;
        B.right = E;

        C.right = F;

        D.left = G;
        E.right = H;

        F.left = I;

        // Call solution
        maximumDiameter sol = new maximumDiameter();
        int dia = sol.maximum(A);
        System.out.println("Diameter: " + dia);

    }

}
