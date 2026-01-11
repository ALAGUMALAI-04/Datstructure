import java.util.LinkedList;
import java.util.Queue;

public class BinaryTreeLL {
    public BinaryNode root;

    public BinaryTreeLL() {
        this.root = null;
    }

    public void preorder(BinaryNode node) {
        if (node == null) {
            return;
        }
        System.out.print(node.value + "\t");
        preorder(node.left);
        preorder(node.right);
    }

    public void inorder(BinaryNode node) {
        if (node == null) {
            return;
        }
        inorder(node.left);
        System.out.print(node.value + " ");
        inorder(node.right);
    }

    public void postorder(BinaryNode node) {
        if (node == null) {
            return;
        }
        postorder(node.left);
        postorder(node.right);
        System.out.print(node.value + " ");
    }

    //level order
    public void levelorder() {
        Queue<BinaryNode> queue = new LinkedList<BinaryNode>();
        queue.add(root);
        while (!queue.isEmpty()) {
            BinaryNode presentNode = queue.remove();
            System.out.print(presentNode.value + " ");
            if (presentNode.left != null) {
                queue.add(presentNode.left);
            }
            if (presentNode.right != null) {
                queue.add(presentNode.right);
            }
        }
    }

    // search the element
    public void search(String value) {
        Queue<BinaryNode> queue = new LinkedList<BinaryNode>();
        queue.add(root);
        while (!queue.isEmpty()) {
            BinaryNode presentNode = queue.remove();
            if (presentNode.value == value) {
                System.out.println("the value" + value + "is found");
                return;
            } else {

                if (presentNode.left != null) {
                    queue.add(presentNode.left);
                }
                if (presentNode.right != null) {
                    queue.add(presentNode.right);
                }
            }
        }
        System.out.println("the value of the node is exists");
    }
    //inserted method
    void insert(String value){
        BinaryNode newNode=new BinaryNode();
        newNode.value=value;
        if (root == null){
            root=newNode;
            System.out.println("inserted new node at root");
            return;
        }
        Queue<BinaryNode> queue=new LinkedList<BinaryNode>();
        queue.add(root);
        while (!queue.isEmpty()) {
            BinaryNode presentNode = queue.remove();
            if (presentNode.left == null) {
                presentNode.left = newNode;
                System.out.println("the nodevalue inserted sucessfully at left"+value);
                break;
            } else if (presentNode.right == null) {
                presentNode.right = newNode;
                System.out.println("the nodevalue inserted sucessfully at right"+value);
                break;

            } else {
                queue.add(presentNode.right);
                queue.add(presentNode.right);
            }
        }

    }
    //get deepest node
    public BinaryNode getDeepestNode(){
        Queue<BinaryNode> queue=new LinkedList<BinaryNode>();
        queue.add(root);
        BinaryNode presentNode=null;
        while (!queue.isEmpty()){
            presentNode= queue.remove();
            if (presentNode.left!=null){
                queue.add(presentNode.left);
            }
            if (presentNode.right!=null){
                queue.add(presentNode.right);
            }
        }
        return presentNode;
    }
    //delete the deepest node
    public void deleteDeepestNode(){
        Queue<BinaryNode> queue=new LinkedList<BinaryNode>();
        queue.add(root);
        BinaryNode previousNode,presentNode=null;
        while (!queue.isEmpty()){
            previousNode=presentNode;
            presentNode= queue.remove();
            if(presentNode.left==null){
                previousNode.right=null;
                return;
            } else if (presentNode.right==null) {
                presentNode.left=null;
                return;
            }
            queue.add(presentNode.left);
            queue.add(presentNode.right);
        }

    }
// delete given node
    void deleteNode(String value){
        Queue<BinaryNode> queue=new LinkedList<BinaryNode>();
        queue.add(root);
        while (!queue.isEmpty()){
            BinaryNode presentNode= queue.remove();
            if (presentNode.value==value){
                presentNode.value=getDeepestNode().value;
                deleteDeepestNode();
                System.out.println("the node is deleted"+value);
                return;
            }
            else {
                if (presentNode.left!=null)queue.add(presentNode.left);
                if (presentNode.right!=null)queue.add(presentNode.right);
            }
        }
        System.out.println("the  node doesnot exist in this tree");
    }
    void deleteBT(){
        root=null;
        System.out.println("BT has been sucessfully deleted");
    }
}

