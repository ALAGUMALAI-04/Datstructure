public class Main {
    public static void main(String[] args) {
        BinaryTree binaryTree=new BinaryTree(5);
binaryTree.insert("a");
        binaryTree.insert("b");
        binaryTree.insert("c");
        binaryTree.insert("d");
        binaryTree.insert("e");
       boolean result= binaryTree.isFull();
        System.out.println(result);
        //binaryTree.preOrder(1);
       // binaryTree.inOrder(1);
       // binaryTree.postOrder(1);
        //binaryTree.levelOrder();
        //binaryTree.search("e");
        binaryTree.delete("d");
        binaryTree.levelOrder();
        binaryTree.deleteBT();
    }
}