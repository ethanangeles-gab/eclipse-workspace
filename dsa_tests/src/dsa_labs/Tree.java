package dsa_labs;

public class Tree {
    class Node {
        String key;
        Node left, right;
        public Node(String item) {
            key = item;
            left = right = null;
        }
    }
    static void breadthFirst(Node root) {
        int h = height(root);
        int i;
        for (i = 1; i <= h; i++)
            printCurrentLevel(root, i);
    }
    static int height(Node root) {
        if (root == null)
            return 0;
        else {
            int leftH = height(root.left);
            int rightH = height(root.right);
            if (leftH > rightH)
                return (leftH + 1);
            else
                return (rightH + 1);
        }
    }
    static void printCurrentLevel(Node root, int level) {
        if (root == null)
            return;
        if (level == 1)
            System.out.print(root.key + " ");
        else if (level > 1) {
            printCurrentLevel(root.left, level - 1);
            printCurrentLevel(root.right, level - 1);
        }
    }
    static int countLeafNodes(Node node){
        if (node == null) {
            return 0;
        }
        if (node.left == null){
            return 1 + countLeafNodes(node.left);
        }
        if (node.right == null) {
            return 1 + countLeafNodes(node.right);
        }
        return (1 + countLeafNodes(node.left) + countLeafNodes(node.right));
    }
    public static void main(String[] args) {
        Tree tree = new Tree();
        Node root = tree.new Node("+");
        root.left = tree.new Node("/");
        root.right = tree.new Node("*");
        root.left.left = tree.new Node("*");
        root.left.right = tree.new Node("-");
        root.right.left = tree.new Node("5");
        root.right.right = tree.new Node("-");
        root.left.left.left = tree.new Node("2");
        root.left.left.right = tree.new Node("3");
        root.left.right.left = tree.new Node("2");
        root.left.right.right = tree.new Node("1");
        root.right.right.left = tree.new Node("4");
        root.right.right.right = tree.new Node("1");
        System.out.print("\nBreadth-First Traversal: ");
        breadthFirst(root);
        System.out.println("\nNumber of leaf nodes: " + countLeafNodes(root));
    }
}