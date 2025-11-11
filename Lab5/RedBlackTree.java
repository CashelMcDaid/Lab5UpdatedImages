// Lab 5 
// L00170935 - Cashel Mc Daid

public class RedBlackTree<T extends Comparable<T>> {

    protected Node root;
    protected StringBuilder insertionOrder = new StringBuilder();

    // insert a value
    public void insert(T value) {
        Node z = new Node(value);
        insertionOrder.append(value).append(",");
        bstInsert(z);
        insertFixup(z);
    }

    // used by viewer
    public void inOrderTraversal() {
        recInOrderTraversal(root);
    }

    // viewer-style insert (keeps parent links)
    protected void insertRec(Node subTreeRoot, Node node) {
        if (subTreeRoot == null) {
            root = node;
            return;
        }
        Node curr = subTreeRoot;
        Node parent = null;
        while (curr != null) {
            parent = curr;
            if (node.value.compareTo(curr.value) < 0) {
                curr = curr.left;
            } else {
                curr = curr.right;
            }
        }
        node.parent = parent;
        if (node.value.compareTo(parent.value) < 0) parent.left = node;
        else parent.right = node;
    }

    // hook for viewer
    protected void handleRedBlack(Node newNode) {
        insertFixup(newNode);
    }

    // plain BST insert
    private void bstInsert(Node z) {
        Node y = null;
        Node x = root;
        while (x != null) {
            y = x;
            if (z.value.compareTo(x.value) < 0) x = x.left;
            else x = x.right;
        }
        z.parent = y;
        if (y == null) root = z;
        else if (z.value.compareTo(y.value) < 0) y.left = z;
        else y.right = z;
    }

    // RB-tree fixup
    private void insertFixup(Node z) {
        while (z.parent != null && z.parent.nodeColourRed) {
            Node p = z.parent;
            Node g = p.parent;
            if (p == g.left) {
                Node u = g.right;
                if (isRed(u)) {
                    p.nodeColourRed = false;
                    u.nodeColourRed = false;
                    g.nodeColourRed = true;
                    z = g;
                } else {
                    if (z == p.right) {
                        z = p;
                        rotateLeft(z);
                        p = z.parent;
                        g = p.parent;
                    }
                    p.nodeColourRed = false;
                    g.nodeColourRed = true;
                    rotateRight(g);
                }
            } else {
                Node u = g.left;
                if (isRed(u)) {
                    p.nodeColourRed = false;
                    u.nodeColourRed = false;
                    g.nodeColourRed = true;
                    z = g;
                } else {
                    if (z == p.left) {
                        z = p;
                        rotateRight(z);
                        p = z.parent;
                        g = p.parent;
                    }
                    p.nodeColourRed = false;
                    g.nodeColourRed = true;
                    rotateLeft(g);
                }
            }
        }
        root.nodeColourRed = false;
    }

    private boolean isRed(Node n) {
        return n != null && n.nodeColourRed;
    }

    // left rotate around x
    protected void rotateLeft(Node x) {
        Node y = x.right;
        if (y == null) return;
        x.right = y.left;
        if (y.left != null) y.left.parent = x;

        y.parent = x.parent;
        if (x.parent == null) root = y;
        else if (x == x.parent.left) x.parent.left = y;
        else x.parent.right = y;

        y.left = x;
        x.parent = y;
    }

    // right rotate around x
    protected void rotateRight(Node x) {
        Node y = x.left;
        if (y == null) return;
        x.left = y.right;
        if (y.right != null) y.right.parent = x;

        y.parent = x.parent;
        if (x.parent == null) root = y;
        else if (x == x.parent.right) x.parent.right = y;
        else x.parent.left = y;

        y.right = x;
        x.parent = y;
    }

    // in-order walk (viewer uses this call)
    private void recInOrderTraversal(Node r) {
        if (r == null) return;
        recInOrderTraversal(r.left);
        recInOrderTraversal(r.right);
    }

    public void preOrderTraversal() {
        recPre(root);
    }

    private void recPre(Node r) {
        if (r == null) return;
        System.out.println(r.toString());
        recPre(r.left);
        recPre(r.right);
    }

    // reset tree
    public void clearAll() {
        root = null;
        insertionOrder.setLength(0);
    }

    // node
    public class Node {
        public T value;
        public Node left, right, parent;
        public boolean nodeColourRed = true;

        public Node(T value) { this.value = value; }

        @Override
        public String toString() {
            String c = nodeColourRed ? "Colour Red" : "Colour Black";
            return "Node [value=" + value + "] [" + c + "]";
        }
    }
}
