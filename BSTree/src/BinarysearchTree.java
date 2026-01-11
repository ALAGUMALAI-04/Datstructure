import java.util.Queue;
import java.util.LinkedList;

public class BinarysearchTree {
    //BinaryNode binaryNode=new BinaryNode();
    BinaryNode root;

    BinarysearchTree() {
        root = null;
    }

    //Insert Method
    private BinaryNode insert(BinaryNode currentNode, int value) {
        if (currentNode == null) {
            BinaryNode newNode = new BinaryNode();
            newNode.value = value;
            System.out.println("the value sucessfully inserted");
            return newNode;
        } else if (value <= currentNode.value) {
            currentNode.Left = insert(currentNode.Left, value);
            return currentNode;
        } else {
            currentNode.Right = insert(currentNode.Right, value);
            return currentNode;
        }

    }

    void insert(int value) {
        root = insert(root, value);
    }

    //PreOrder traversal
    public void preOrder(BinaryNode node) {
        if (node == null) {
            return;
        }
        System.out.print(node.value + "->");
        preOrder(node.Left);
        preOrder(node.Right);

    }

    // Inorder traversal
    public void Inorder(BinaryNode node) {
        if (node == null) {
            return;
        }
        Inorder(node.Left);
        System.out.print(node.value + "->");
        Inorder(node.Right);
    }

    //postorder traversal
    void postOrder(BinaryNode node) {
        if (node == null) return;

        postOrder(node.Left);           // LEFT
        postOrder(node.Right);          // RIGHT
        System.out.print(node.value + "->"); // ROOT
    }

    //Level Order
    public void Levelorder() {
        Queue<BinaryNode> queue = new LinkedList<BinaryNode>();
        queue.add(root);
        while (!queue.isEmpty()) {
            BinaryNode presentNode = queue.remove();
            System.out.print(presentNode.value + " ");
            if (presentNode.Left != null) {
                queue.add(presentNode.Left);
            }
            if (presentNode.Right != null) {
                queue.add(presentNode.Right);
            }
        }
    }

    BinaryNode search(BinaryNode node, int value) {
        if (node == null) {
            System.out.println("value" + value + "value not found");
            return null;
        } else if (node.value == value) {
            System.out.println("value" + value + "found in bst");
            return node;
        } else if (value < node.value) {
            return search(node.Left, value);
        } else {
            return search(node.Right, value);
        }
    }

    //Minimum node
    public static BinaryNode minimumNode(BinaryNode root) {
        if (root.Left == null) {
            return root;
        } else {
            return minimumNode(root.Left);
        }
    }

    //Delete node
    public BinaryNode deleteNode(BinaryNode root, int value) {
        if (root == null) {
            System.out.println("value not found in bst");
            return null;
        }

        if (value < root.value) {
            root.Left = deleteNode(root.Left, value);
        } else if (value > root.value) {
            root.Right = deleteNode(root.Right, value);
        } else {
            if (root.Left != null && root.Right != null) {
                BinaryNode temp = root;
                BinaryNode miniNodeforRight = minimumNode(temp.Right);
                root.value = miniNodeforRight.value;
                root.Right = deleteNode(root.Right, miniNodeforRight.value);
            } else if (root.Left != null) {
                root = root.Left;
            } else if (root.Right != null) {
                root = root.Right;
            } else {
               root = null;
            }
        }
        return root;

    }
    //delete bst
    public void deletebst(){
        root=null;
        System.out.println("Bst has been deleted sucessfully");
    }
}

