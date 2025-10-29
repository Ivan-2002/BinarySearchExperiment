//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        MyBinarySearchTree tree = new MyBinarySearchTree();

        tree.insert(10);
        tree.insert(5);
        tree.insert(15);
        tree.insert(2);
        tree.insert(7);
        tree.insert(12);
        tree.insert(20);

        // preorder traversal, visits or prints all nodes in preorder order
        tree.preorder();
        System.out.println("\n");
        // inorder traversal, visits or pints all nodes in inorder order
        tree.inorder();
        System.out.println("\n");
        // postorder traversal, visits or prints al nodes in postorder order
        tree.postorder();
    }
}