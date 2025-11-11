// Lab 5
// L00170935 - Cashel Mc Daid

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import javax.swing.*;

public class GraphPanel extends JComponent {

    private static final int WIDE = 640;
    private static final int HIGH = 480;
    private static final int RADIUS = 35;
    private static final Random rnd = new Random();
    private ControlPanel control = new ControlPanel();
    private int radius = RADIUS;
    private Kind kind = Kind.Circular;
    private List<DisplayNode> nodes = new ArrayList<DisplayNode>();
    private List<DisplayNode> selected = new ArrayList<DisplayNode>();
    private List<Edge> edges = new ArrayList<Edge>();
    private List<Integer> insertionsInOrder = new ArrayList<Integer>();

    private Point mousePt = new Point(WIDE / 2, HIGH / 2);
    private Rectangle mouseRect = new Rectangle();
    private boolean selecting = false;

    private BinarySearchTreeViewCapable<Integer> myTree = new BinarySearchTreeViewCapable<Integer>();

    public static void main(String[] args) throws Exception {
        EventQueue.invokeLater(new Runnable() {

            public void run() {
                JFrame f = new JFrame("RedBlackTree");
                f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
                GraphPanel gp = new GraphPanel();
                f.add(gp.control, BorderLayout.NORTH);
                f.add(new JScrollPane(gp), BorderLayout.CENTER);

                f.getRootPane().setDefaultButton(gp.control.newDefaultButton);
                f.pack();
                f.setLocationByPlatform(true);
                f.setVisible(true);
            }
        });
    }

    public GraphPanel() {
        this.setOpaque(true);
    }

    @Override
    public Dimension getPreferredSize() {
        return new Dimension(WIDE, HIGH);
    }

    @Override
    public void paintComponent(Graphics g) {
        myTree.inOrderTraversal();

        g.setColor(new Color(0x00f0f0f0));
        g.fillRect(0, 0, getWidth(), getHeight());
        for (Edge e : edges) {
            e.draw(g);
        }
        for (DisplayNode n : nodes) {
            n.draw(g);
        }

        String nodeDisplayString = "Insertion Order of Nodes: ";
        for (Integer currNodeVal : insertionsInOrder) {
            nodeDisplayString += (currNodeVal + ",");
        }

        g.setColor(Color.BLACK);
        g.setFont(new Font("TimesRoman", Font.BOLD, 16));
        g.drawString(nodeDisplayString, 5, 20);

        if (selecting) {
            g.setColor(Color.darkGray);
            g.drawRect(mouseRect.x, mouseRect.y, mouseRect.width, mouseRect.height);
        }
    }

    public JToolBar getControlPanel() {
        return control;
    }

    private class ControlPanel extends JToolBar {

        private Action clearAll = new ClearAction("Clear");
        private Action kind = new KindComboAction("Kind");
        private JTextField insertValue = new JTextField();
        private Action insert = new InsertAction("Insert", insertValue);

        private JButton newDefaultButton = new JButton(insert);
        private JComboBox<Kind> kindCombo = new JComboBox<Kind>();

        ControlPanel() {
            this.setLayout(new FlowLayout(FlowLayout.LEFT));
            this.setBackground(Color.lightGray);

            this.add(new JButton(clearAll));
            this.add(kindCombo);

            this.add(newDefaultButton);

            insertValue.setColumns(5);
            this.add(insertValue);

            JMenu subMenu = new JMenu("Kind");
            for (Kind k : Kind.values()) {
                kindCombo.addItem(k);
                subMenu.add(new JMenuItem(new KindItemAction(k)));
            }

            kindCombo.addActionListener(kind);
        }

        class KindItemAction extends AbstractAction {

            private Kind k;

            public KindItemAction(Kind k) {
                super(k.toString());
                this.k = k;
            }

            @Override
            public void actionPerformed(ActionEvent e) {
                kindCombo.setSelectedItem(k);
            }
        }
    }

    private class InsertAction extends AbstractAction {
        private JTextField insertVal;

        public InsertAction(String name, JTextField insertVal) {
            super(name);
            this.insertVal = insertVal;
        }

        public void actionPerformed(ActionEvent e) {
            if (insertVal.getText().trim().isEmpty()) return;
            Integer valToInsert = Integer.valueOf(insertVal.getText().trim());
            insertionsInOrder.add(valToInsert);

            myTree.insert(valToInsert);
            myTree.computeNodePositions();

            insertVal.setText("");
            repaint();
        }
    }

    private class ClearAction extends AbstractAction {

        public ClearAction(String name) {
            super(name);
        }

        public void actionPerformed(ActionEvent e) {

            myTree.root = null;
            myTree.myRoot = null;
            nodes.clear();
            edges.clear();
            insertionsInOrder.clear();
            repaint();
        }
    }

    private class KindComboAction extends AbstractAction {

        public KindComboAction(String name) {
            super(name);
        }

        public void actionPerformed(ActionEvent e) {
            JComboBox combo = (JComboBox) e.getSource();
            kind = (Kind) combo.getSelectedItem();
            DisplayNode.updateKind(nodes, kind);
            repaint();
        }
    }

    private enum Kind {
        Circular, Rounded, Square;
    }

    private static class Edge {

        private DisplayNode n1;
        private DisplayNode n2;

        public Edge(DisplayNode n1, DisplayNode n2) {
            this.n1 = n1;
            this.n2 = n2;
        }

        public void draw(Graphics g) {
            Point p1 = n1.getLocation();
            Point p2 = n2.getLocation();
            g.setColor(Color.darkGray);
            g.drawLine(p1.x, p1.y, p2.x, p2.y);
        }
    }

    private static class DisplayNode {

        private Point p;
        private int r;
        private Color color;
        private Kind kind;
        private boolean selected = false;
        private Rectangle b = new Rectangle();

        private Integer nodeValue;
        private boolean hasNodeValue;

        public DisplayNode(Point p, int r, Color color, Kind kind) {
            this.p = p;
            this.r = r;
            this.color = color;
            this.kind = kind;
            hasNodeValue = false;
            setBoundary(b);
        }

        public DisplayNode(Point p, int r, Color color, Kind kind, Integer value) {
            this.p = p;
            this.r = r;
            this.color = color;
            this.kind = kind;
            this.nodeValue = value;
            hasNodeValue = true;
            setBoundary(b);
        }

        private void setBoundary(Rectangle b) {
            b.setBounds(p.x - r, p.y - r, 2 * r, 2 * r);
        }

        public void draw(Graphics g) {
            g.setColor(this.color);
            if (this.kind == Kind.Circular) {
                g.fillOval(b.x, b.y, b.width, b.height);
            } else if (this.kind == Kind.Rounded) {
                g.fillRoundRect(b.x, b.y, b.width, b.height, r, r);
            } else if (this.kind == Kind.Square) {
                g.fillRect(b.x, b.y, b.width, b.height);
            }

            g.setColor(Color.WHITE);
            g.setFont(new Font("Courier", Font.BOLD, 24));
            if (hasNodeValue) {
                int numDigits = nodeValue.toString().length();
                g.drawString(nodeValue.toString(),
                        p.x - BinarySearchTreeViewCapable.NodeConstants.X_CHAROFFSET * numDigits,
                        p.y + BinarySearchTreeViewCapable.NodeConstants.Y_CHAROFFSET);
            }
            if (selected) {
                g.setColor(Color.darkGray);
                g.drawRect(b.x, b.y, b.width, b.height);
            }
        }

        public Point getLocation() { return p; }
        public boolean contains(Point p) { return b.contains(p); }
        public boolean isSelected() { return selected; }
        public void setSelected(boolean selected) { this.selected = selected; }

        public static void updateKind(List<DisplayNode> list, Kind kind) {
            for (DisplayNode n : list) {
                if (n.isSelected()) n.kind = kind;
            }
        }
    }

    public class BinarySearchTreeViewCapable<T extends Comparable<T>> extends RedBlackTree<T>
    {
        protected MyNode myRoot;

        public int totalNodes = 0;
        public int maxHeight= 0;

        public int treeHeight(Node t){
            if(t==null) return -1;
            else return 1 + Math.max(treeHeight(t.left),treeHeight(t.right));
        }

        public void computeNodePositions() {
            int depth = 1;
            totalNodes = 0;
            nodes.clear();
            edges.clear();
            recInOrderTraversal(myRoot, depth);
        }

        private void recInOrderTraversal(MyNode subTreeRoot, int depth)
        {
            if(subTreeRoot == null) return;
            recInOrderTraversal((MyNode)subTreeRoot.left, depth + 1);
            processNode(subTreeRoot, depth);
            recInOrderTraversal((MyNode)subTreeRoot.right, depth + 1);
        }

        private void processNode(MyNode node, int depth)
        {
            Color nodeColour = (node.nodeColourRed) ? Color.red : Color.black;

            node.xpos = totalNodes++;
            node.ypos = depth;
            Point p = new Point(NodeConstants.X_OFFSET + node.xpos * NodeConstants.X_OFFSET,
                                NodeConstants.Y_OFFSET + node.ypos * NodeConstants.Y_OFFSET);

            DisplayNode currDisplayNode = new DisplayNode(p, 30, nodeColour, kind, (Integer)node.value);
            node.refToDisplayNode = currDisplayNode;

            if(node.parent != null)
            {
                DisplayNode parentDisplayNode = ((MyNode)node.parent).refToDisplayNode;
                Edge currEdge = new Edge(currDisplayNode, parentDisplayNode);
                edges.add(currEdge);
            }
            nodes.add(currDisplayNode);
        }

        @Override
        public void insert(T value){
            MyNode node = new MyNode(value);

            if ( myRoot == null ) {
                myRoot = node;
            } else {
                super.insertRec(myRoot, node);
            }

            super.root = myRoot;
            super.handleRedBlack(node);
            myRoot = (BinarySearchTreeViewCapable<T>.MyNode)root;

            myTree.computeNodePositions();
            myTree.maxHeight=myTree.treeHeight(myTree.root);
        }

        public final class NodeConstants
        {
            public static final int X_OFFSET = 100;
            public static final int Y_OFFSET = 50;
            public static final int X_CHAROFFSET = 5;
            public static final int Y_CHAROFFSET = 5;
        }

        public class MyNode extends RedBlackTree<T>.Node
        {
            public int xpos;
            public int ypos;

            public DisplayNode refToDisplayNode;

            public MyNode(T value) {
                super(value);
            }

            @Override
            public String toString()
            {
                return super.toString() + " xpos: " + xpos + " ypos: " + ypos;
            }
        }
    }
}
