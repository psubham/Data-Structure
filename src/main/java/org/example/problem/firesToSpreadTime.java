package org.example.problem;

import org.example.problem.helper.TreeNode;

import java.util.HashMap;
import java.util.Map;

/*
             1
           /   \
         2       3
       /   \       \
     4       5       6
    /         \     /
   7           8   9

 */
public class firesToSpreadTime implements irunner{

    public int maxTime(TreeNode node, Integer targetElement){
        calculateTime(node, targetElement);
        return maxTime;
    }
    int maxTime = 0;
    private Map<TreeNode, Integer> heightMemo = new HashMap<>();


    private int calculateTime(TreeNode node, Integer targetElement){
        if(node == null)
            return -1;

        if(node.val == targetElement){
            int left = height(node.left);
            int right = height(node.right);
            int maxCurr = Math.max(left, right);
            if(maxCurr > maxTime){
                maxTime = maxCurr;
            }
            return 0;
        }
        int leftVal = calculateTime(node.left,  targetElement);

        if(leftVal != -1){
            int right = height(node.right);
            maxTime = Math.max(maxTime, leftVal + 1 + right);
            return leftVal + 1;
        }
        int rightVal = calculateTime(node.right,  targetElement);
        if(rightVal != -1){
            int left = height(node.left);
            maxTime = Math.max(maxTime, rightVal + 1 + left);
            return rightVal + 1;
        }
        return  -1;
    }
    private int height(TreeNode node){
        if(node == null) return 0;
        if (heightMemo.containsKey(node)) return heightMemo.get(node);

        int h = 1 + Math.max(height(node.left), height(node.right));
        heightMemo.put(node, h);
        return  h;
    }

    @Override
    public void runner() {
        TreeNode A = new TreeNode(1);
         TreeNode B = new  TreeNode(2);
         TreeNode C = new  TreeNode(3);
         TreeNode D = new  TreeNode(4);
         TreeNode E = new  TreeNode(5);
         TreeNode F = new  TreeNode(6);
         TreeNode G = new  TreeNode(7);
         TreeNode H = new  TreeNode(8);
         TreeNode I = new  TreeNode(9);

        // Build the tree
        A.left = B;
        A.right = C;
        B.left = D;
        B.right = E;
        C.right = F;
        D.left = G;
        E.right = H;
        F.left = I;
        firesToSpreadTime sol = new firesToSpreadTime();
        int dia = sol.maxTime(A, A.val);
        System.out.println("Diameter: " + dia);
    }
}
