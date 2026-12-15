public class FlattenBinaryTree {

    // TreeNode class
    static class TreeNode {
        int val;
        TreeNode left;
        TreeNode right;

        TreeNode(int val) {
            this.val = val;
        }
    }

    // Flatten Binary Tree
    public static void flatten(TreeNode root) {

        while (root != null) {

            if (root.left != null) {

                TreeNode curr = root.left;

                // Find the rightmost node of the left subtree
                while (curr.right != null) {
                    curr = curr.right;
                }

                // Connect rightmost node to original right subtree
                curr.right = root.right;

                // Move left subtree to the right
                root.right = root.left;

                // Set left pointer to null
                root.left = null;
            }

            // Move to the next node
            root = root.right;
        }
    }

    // Print flattened tree
    public static void printFlattened(TreeNode root) {

        while (root != null) {
            System.out.print(root.val + " ");

            // Check whether left pointer is null
            if (root.left != null) {
                System.out.print("(Left pointer is not null!)");
            }

            root = root.right;
        }
    }

    public static void main(String[] args) {

        /*
         * 1
         * / \
         * 2 5
         * / \ \
         * 3 4 6
         */

        // Creating binary tree
        TreeNode root = new TreeNode(1);

        root.left = new TreeNode(2);
        root.right = new TreeNode(5);

        root.left.left = new TreeNode(3);
        root.left.right = new TreeNode(4);

        root.right.right = new TreeNode(6);

        System.out.println("Before Flattening:");
        System.out.println("Binary Tree created successfully.");

        // Flatten the tree
        flatten(root);

        System.out.println("\nAfter Flattening:");

        // Print linked list
        printFlattened(root);
    }
}