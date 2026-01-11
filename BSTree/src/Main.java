import org.w3c.dom.Node;

public class Main {
    public static void main(String[] args) {
        BinarysearchTree bst=new BinarysearchTree();
       bst.insert(10);
        bst.insert(20);
        bst.insert(60);
        bst.insert(100);
        bst.insert(15);
        bst.insert(18);
//bst.preOrder(bst.root);
        //bst.Inorder(bst.root);
       // bst.postOrder(bst.root);
        //bst.Levelorder();
        /*bst.search(bst.root, 100);
        bst.search(bst.root, 1);*/
        bst.deleteNode(bst.root,100);
        bst.deletebst();
        bst.Levelorder();

    }
}