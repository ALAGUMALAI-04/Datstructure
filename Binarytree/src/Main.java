public class Main {
    public static void main(String[] args) {
        BinaryTreeLL binaryTreeLL=new BinaryTreeLL();
        BinaryNode n1=new BinaryNode();
        n1.value="n1";
        BinaryNode n2=new BinaryNode();
        n2.value="n2";
        BinaryNode n3=new BinaryNode();
        n3.value="n3";
        BinaryNode n4=new BinaryNode();
        n4.value="n4";
        BinaryNode n5=new BinaryNode();
        n5.value="n5";
        BinaryNode n6=new BinaryNode();
        n6.value="n6";
        BinaryNode n7=new BinaryNode();
        n7.value="n7";
        BinaryNode n8=new BinaryNode();
        n8.value="n8";
        BinaryNode n9=new BinaryNode();
        n9.value="n9";
        n1.left=n2;
        n1.right=n3;
        n2.left=n4;
        n2.right=n5;
        n3.right=n7;
        n3.left=n6;
        n4.left=n8;
        n4.right=n9;
        binaryTreeLL.root=n1;
       // binaryTreeLL.preorder(binaryTreeLL.root);
      //  binaryTreeLL.inorder(binaryTreeLL.root);
       // binaryTreeLL.postorder(binaryTreeLL.root);
        //binaryTreeLL.search("n6");
        binaryTreeLL.insert("n10");
        System.out.println( binaryTreeLL.getDeepestNode().value);
        binaryTreeLL.levelorder();
        System.out.println("");
        binaryTreeLL.deleteDeepestNode();
        binaryTreeLL.levelorder();
        binaryTreeLL.deleteNode("n9");
        binaryTreeLL.deleteBT();

    }

}