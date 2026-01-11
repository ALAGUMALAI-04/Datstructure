import org.w3c.dom.Node;

Node class{
    int value;
    Node.next;
    public Node(int value){
        this.value=value;
        this.next=null;
    }
}

public class Main {
        Node head;
        Node tail;
        int size;
        public void insert(int value){
            Node node=new Node(value);
            node.next=head;
            node.next=null;
            if (tail==nul){
                tail =head;
            }
            size+=1;
        }

    public static void main(String[] args) 
            main.insert(10);
    }
}