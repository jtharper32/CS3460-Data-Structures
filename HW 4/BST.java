public class BST {
    private Node root;

    public BST() {
        root = null;
    }
    
    // (a) Insert a new node with key "time" and associated Request "req"
    public void insert(int time, Request req) {
        root = insert(root, time, req);
    }
    
    // Recursive helper for insert
    private Node insert(Node node, int time, Request req) {
        if (node == null) {
            return new Node(time, req);
        }
        if (time < node.time) {
            node.left = insert(node.left, time, req);
        } else if (time > node.time) {
            node.right = insert(node.right, time, req);
        }
        // If equal, you can decide to do nothing or handle duplicates.
        return node;
    }
    
    // (b) Find predecessor: the largest node with key < time.
    public Node pred(int time) {
        Node predecessor = null;
        Node current = root;
        while (current != null) {
            if (time > current.time) {
                predecessor = current;
                current = current.right;
            } else {
                current = current.left;
            }
        }
        return predecessor;
    }
    
    // (c) Find successor: the smallest node with key > time.
    public Node succ(int time) {
        Node successor = null;
        Node current = root;
        while (current != null) {
            if (time < current.time) {
                successor = current;
                current = current.left;
            } else {
                current = current.right;
            }
        }
        return successor;
    }
    
    // (d) Return the node with the smallest key in the tree.
    public Node min() {
        if (root == null) return null;
        Node current = root;
        while (current.left != null) {
            current = current.left;
        }
        return current;
    }
    
    // (e) Return the node with the largest key in the tree.
    public Node max() {
        if (root == null) return null;
        Node current = root;
        while (current.right != null) {
            current = current.right;
        }
        return current;
    }
    
    // (f) Delete the node with the given key "time" from the tree.
    public void delete(int time) {
        root = delete(root, time);
    }
    
    // Recursive deletion helper.
    private Node delete(Node node, int time) {
        if (node == null) {
            return null;
        }
        if (time < node.time) {
            node.left = delete(node.left, time);
        } else if (time > node.time) {
            node.right = delete(node.right, time);
        } else {
            // Node to delete found.
            // Case 1: no child or only one child.
            if (node.left == null) {
                return node.right;
            } else if (node.right == null) {
                return node.left;
            }
            // Case 2: two children.
            // Find the in-order successor (minimum in right subtree).
            Node succ = min(node.right);
            // Copy successor's data into current node.
            node.time = succ.time;
            node.req = succ.req;
            // Delete the successor from right subtree.
            node.right = delete(node.right, succ.time);
        }
        return node;
    }
    
    // Helper to find minimum in a subtree.
    private Node min(Node node) {
        while (node.left != null) {
            node = node.left;
        }
        return node;
    }
    
    // (g) Print the tree contents in sorted order (in-order traversal).
    public void print() {
        print(root);
    }
    
    // Recursive in-order traversal.
    private void print(Node node) {
        if (node != null) {
            print(node.left);
            System.out.println(node.toString());
            print(node.right);
        }
    }
}

