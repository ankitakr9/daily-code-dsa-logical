
import java.util.*;

class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode(int x) {
        val = x;
    }
}

public class NodeKDistanceBinaryTree {

    static List<Integer> ans = new ArrayList<>();

    public static List<Integer> distanceK(TreeNode root, TreeNode target, int k) {

        ans.clear();

        distanceKHelper(root, target, k);

        return ans;
    }

    static int distanceKHelper(TreeNode root, TreeNode target, int k) {

        if (root == null) {
            return -1;
        }

        if (root == target) {
            printKNodeDown(root, k);
            return 0;
        }

        int dl = distanceKHelper(root.left, target, k);

        if (dl != -1) {

            if (dl + 1 == k) {
                ans.add(root.val);
            } else {
                printKNodeDown(root.right, k - dl - 2);
            }

            return 1 + dl;
        }

        int dr = distanceKHelper(root.right, target, k);

        if (dr != -1) {

            if (dr + 1 == k) {
                ans.add(root.val);
            } else {
                printKNodeDown(root.left, k - dr - 2);
            }

            return 1 + dr;
        }

        return -1;
    }

    static void printKNodeDown(TreeNode root, int k) {

        if (root == null || k < 0) {
            return;
        }

        if (k == 0) {
            ans.add(root.val);
            return;
        }

        printKNodeDown(root.left, k - 1);
        printKNodeDown(root.right, k - 1);
    }

    public static void main(String[] args) {

        /*
         * 3
         * / \
         * 5 1
         * / \ / \
         * 6 2 0 8
         * / \
         * 7 4
         */

        TreeNode root = new TreeNode(3);

        root.left = new TreeNode(5);
        root.right = new TreeNode(1);

        root.left.left = new TreeNode(6);
        root.left.right = new TreeNode(2);

        root.right.left = new TreeNode(0);
        root.right.right = new TreeNode(8);

        root.left.right.left = new TreeNode(7);
        root.left.right.right = new TreeNode(4);

        TreeNode target = root.left;

        int k = 2;

        List<Integer> result = distanceK(root, target, k);

        System.out.println("Nodes at distance " + k + " from target " + target.val + ":");

        System.out.println(result);
    }
}