// Tester for Lab 1 to 4
// L00170935 - Cashel Mc Daid

public class BinaryTreeTester1 {

    public static void main(String[] args) {

        // Week 4 (Lab 4)
        // Build 1,2,3 and should detect RR and rotate left at 1
        RedBlackTree<Integer> myTree = new RedBlackTree<>();
        myTree.insert(1);
        myTree.insert(2);
        myTree.insert(3);
        myTree.preOrderTraversal();   

        // Week 3 (Lab 3): Red Uncle recolour 
        /*
        RedBlackTree<Integer> rb = new RedBlackTree<>();
        rb.insert(10);
        rb.insert(5);
        rb.insert(15);
        rb.insert(20);   // red-uncle -> recolour + recurse
        rb.preOrderTraversal();
        */


        // Week 2 (Lab 2): BST rotations 
        /*
        BinarySearchTree<Integer> t = new BinarySearchTree<>();
        t.insert(50);
        t.insert(31);
        t.insert(69);
        t.insert(57);
        t.insert(90);
        t.insert(99);

        System.out.println("Original (pre-order)");
        t.preOrderTraversal(); System.out.println();

        t.rotateTreeLeft();
        System.out.println("After rotateTreeLeft (pre-order)");
        t.preOrderTraversal(); System.out.println();

        t.rotateTreeRight();
        System.out.println("After rotateTreeRight (pre-order)");
        t.preOrderTraversal(); System.out.println();

        t.rotateSubtreeLeftByValue(69);
        System.out.println("After rotateSubtreeLeftByValue(69) (pre-order)");
        t.preOrderTraversal(); System.out.println();

        System.out.println("In-order (should stay sorted)");
        t.inOrderTraversal(); System.out.println();
        */


        //  Week 1 (Lab 1): BST basics
        /*
        // Integers
        BinarySearchTree<Integer> myBST = new BinarySearchTree<>();
        myBST.insert(40);
        myBST.insert(32);
        myBST.insert(37);
        myBST.insert(34);
        myBST.insert(26);
        myBST.insert(29);
        myBST.insert(18);
        myBST.insert(20);
        myBST.insert(10);
        myBST.insert(49);
        myBST.insert(60);
        myBST.insert(70);
        myBST.insert(80);
        myBST.insert(75);
        myBST.insert(55);

        System.out.println("In-order:");
        myBST.inOrderTraversal(); System.out.println();

        System.out.println("Pre-order:");
        myBST.preOrderTraversal(); System.out.println();

        System.out.println("Post-order:");
        myBST.postOrderTraversal(); System.out.println();

        System.out.println("Tree contains " + myBST.countNodes() + " nodes");
        System.out.println("Find Minimum: " + myBST.findMinimum());
        System.out.println("Find Maximum: " + myBST.findMaximum());
        System.out.println("Find 80: " + myBST.find(80));
        System.out.println("Find 999 (not present): " + myBST.find(999));

        // People sorted by surname
        BinarySearchTree<Person> people = new BinarySearchTree<>();
        people.insert(new Person("Amelia", "Quinn", 20));
        people.insert(new Person("Olivia", "McLoone", 12));
        people.insert(new Person("Emily", "Thompson", 26));
        people.insert(new Person("Isla", "Wright", 30));
        people.insert(new Person("Ava", "Jackson", 60));
        people.insert(new Person("Jack", "Gallagher", 55));
        people.insert(new Person("Oliver", "Browne", 42));
        people.insert(new Person("Charlie", "Hardinge", 8));
        people.insert(new Person("Jacob", "Twist", 19));

        System.out.println("\nPeople (in-order by surname):");
        people.inOrderTraversal();
        System.out.println("\nMin surname: " + people.findMinimum());
        System.out.println("Max surname: " + people.findMaximum());
        System.out.println("Find Browne: " + people.find(new Person("X","Browne",0)));
        System.out.println("Find Zedward (not present): " + people.find(new Person("X","Zedward",0)));
        */
    }
}
