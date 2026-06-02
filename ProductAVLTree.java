class AVLNode {
    int key;
    AVLNode left, right;
    int height = 1;

    AVLNode(int key) {
        this.key = key;
    }
}

public class ProductAVLTree {

    static int height(AVLNode n) {
        return n == null ? 0 : n.height;
    }

    static int balance(AVLNode n) {
        return n == null ? 0 : height(n.left) - height(n.right);
    }

    static void updateHeight(AVLNode n) {
        if (n != null)
            n.height = 1 + Math.max(height(n.left), height(n.right));
    }

    static AVLNode rotateRight(AVLNode y) {
        AVLNode x = y.left;
        AVLNode t2 = x.right;

        x.right = y;
        y.left = t2;

        updateHeight(y);
        updateHeight(x);

        return x;
    }

    static AVLNode rotateLeft(AVLNode x) {
        AVLNode y = x.right;
        AVLNode t2 = y.left;

        y.left = x;
        x.right = t2;

        updateHeight(x);
        updateHeight(y);

        return y;
    }

    static AVLNode insert(AVLNode node, int key) {

        if (node == null)
            return new AVLNode(key);

        if (key < node.key)
            node.left = insert(node.left, key);
        else if (key > node.key)
            node.right = insert(node.right, key);
        else
            return node;

        updateHeight(node);

        int bf = balance(node);

        // LL
        if (bf > 1 && key < node.left.key)
            return rotateRight(node);

        // RR
        if (bf < -1 && key > node.right.key)
            return rotateLeft(node);

        // LR
        if (bf > 1 && key > node.left.key) {
            node.left = rotateLeft(node.left);
            return rotateRight(node);
        }

        // RL
        if (bf < -1 && key < node.right.key) {
            node.right = rotateRight(node.right);
            return rotateLeft(node);
        }

        return node;
    }

    static AVLNode minNode(AVLNode node) {
        while (node.left != null)
            node = node.left;
        return node;
    }

    static AVLNode delete(AVLNode node, int key) {

        if (node == null)
            return null;

        if (key < node.key)
            node.left = delete(node.left, key);

        else if (key > node.key)
            node.right = delete(node.right, key);

        else {

            if (node.left == null)
                return node.right;

            if (node.right == null)
                return node.left;

            AVLNode succ = minNode(node.right);

            node.key = succ.key;

            node.right = delete(node.right, succ.key);
        }

        updateHeight(node);

        int bf = balance(node);

        // LL
        if (bf > 1 && balance(node.left) >= 0)
            return rotateRight(node);

        // LR
        if (bf > 1 && balance(node.left) < 0) {
            node.left = rotateLeft(node.left);
            return rotateRight(node);
        }

        // RR
        if (bf < -1 && balance(node.right) <= 0)
            return rotateLeft(node);

        // RL
        if (bf < -1 && balance(node.right) > 0) {
            node.right = rotateRight(node.right);
            return rotateLeft(node);
        }

        return node;
    }

    static void inorder(AVLNode node) {
        if (node == null)
            return;

        inorder(node.left);
        System.out.print(node.key + " ");
        inorder(node.right);
    }

    public static void main(String[] args) {

        int[] productIDs = {
            110, 120, 130, 140, 150, 160,
            170, 180, 190, 200, 210, 220, 230
        };

        AVLNode root = null;

        for (int id : productIDs)
            root = insert(root, id);

        System.out.print("AVL Inorder after insertions: ");
        inorder(root);

        System.out.println("\nAVL Height after insertions: "
                + height(root));

        int[] deletions = {120, 190, 160};

        for (int id : deletions) {
            root = delete(root, id);
            System.out.println("After deleting Product-ID "
                    + id + ", Height: " + height(root));
        }

        System.out.print("Final AVL Inorder: ");
        inorder(root);
    }
}