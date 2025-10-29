import org.w3c.dom.Node;
/*
Traversals
• Preorder (LRN)
• Inorder (LNR)
• Postorder (NLR)
• L - go left
• R - go right
• N - visit
 */

public class MyBinarySearchTree {
    private MyTreeNode root;

    public MyBinarySearchTree() {
        root = null;
    }

    public boolean isEmpty() {
        return root == null;
    }

    public void insert(int value) {
        this.root = insert(this.root, value);

    }

    private MyTreeNode insert(MyTreeNode root, int value) {
        if (root == null) {
            root = new MyTreeNode();
            root.setVal(value);
            root.setLeft(null);
            root.setRight(null);
        } else if (value < root.getVal()) {
            MyTreeNode subTree = insert(root.getLeft(), value);
            root.setLeft(subTree);
        } else if (value > root.getVal()) {
            MyTreeNode subTree = insert(root.getRight(), value);
            root.setRight(subTree);
        }
        return root;
    }
    // do yourself
    public void delete(int value) {
        delete(root);
    }
    public void delete(MyTreeNode root) {
        delete(root.getRight());  //R
        while (root.getLeft() != null) {
            delete(root.getLeft()); //R
            int temp = root.getLeft().getVal();
            root.setLeft(root.getLeft());
            root = root.getLeft();

        }
    }
    // do yourself
    public void  preorder() {
        preorder(root);
    }
    public void preorder(MyTreeNode root) {
        if (root != null) {
            inorder(root.getLeft());                //L
            inorder(root.getRight());               //R
            System.out.print(root.getVal() + " ");  //N
        }
    }
    public void inorder() {
        inorder(root);
    }
    private void inorder(MyTreeNode root) {
        if (root != null) {
            inorder(root.getLeft());                //L
            System.out.print(root.getVal() + " ");  //N
            inorder(root.getRight());               //R
        }
    }
    //do yourself
    public void postorder() {
        postorder(root);
    }
    public void postorder(MyTreeNode root) {
        if (root != null) {
            System.out.print(root.getVal() + " ");  //N
            inorder(root.getLeft());                //L
            inorder(root.getRight());               //R
        }
    }


}
