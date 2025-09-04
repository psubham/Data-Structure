package org.example.problem;


import org.example.problem.helper.TreeNode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/*
             1
           /   \
         2       3
       /   \       \
     4       5       6
    /         \     /
   7           8   9

 */
public class maximumDiameterWithPath implements irunner {
    int max = 0;
    List<Integer> maxList;
    public int maximum(TreeNode treeNode){
        if(treeNode == null)
            return 0;
        compututeDepth(treeNode);
        return max;
    }
    private NodeInfo compututeDepth(TreeNode treeNode){
        if (treeNode == null) return new NodeInfo(null, 0, new ArrayList<>());

        NodeInfo leftInfo = compututeDepth(treeNode.left);
        NodeInfo rightInfo = compututeDepth(treeNode.right);

        int currentDepth = Math.max(leftInfo.depth, rightInfo.depth) + 1 ;
        int currentDiameter = leftInfo.depth + rightInfo.depth;
        if(currentDiameter > max){
            max = currentDiameter;
            maxList = new ArrayList<>();
            maxList.addAll(leftInfo.nodeList);
            maxList.add(treeNode.val);
            maxList.addAll(reverseNode(rightInfo.nodeList));
        }
        List<Integer> nodeList = leftInfo.depth > rightInfo.depth ? leftInfo.nodeList : rightInfo.nodeList;
        nodeList = new ArrayList<>(nodeList);
        nodeList.add(treeNode.val);
        return new NodeInfo(treeNode, currentDepth,nodeList);
    }
    class NodeInfo{
        public TreeNode node;
        public List<Integer> nodeList;

        public int depth;
        public NodeInfo(TreeNode node , int depth, List<Integer> nodeList)
        {
            this.node = node;
            this.depth = depth;
            this.nodeList = nodeList;
        }

    }
    private List<Integer> reverseNode(List<Integer> nodeList){
        ArrayList<Integer> list = new ArrayList<>(nodeList);
        Collections.reverse(list);
        return list;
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
        maximumDiameterWithPath sol = new maximumDiameterWithPath();
        int dia = sol.maximum(A);
        System.out.println("Diameter: " + dia);

    }

}
