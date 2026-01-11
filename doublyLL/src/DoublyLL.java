public class DoublyLL {
    class Node {
        int value;
        Node next;
        Node prev;
    }

    public Node head;
    public Node tail;
    public int size;

    public Node nodecreation(int value) {
        Node node = new Node();
        node.value = value;
        node.next = null;
        node.prev = null;
        head = node;
        tail = node;
        size = 1;
        return head;
    }

    public void insertion(int location, int value) {
        Node node = new Node();
        node.value = value;

        if (head == null) {
            nodecreation(value);
            return;
        } else if (location == 0) {
            node.next = head;
            node.prev = null;
            head.prev = node;
        } else if (location >= size) {
            node.next = null;
            node.prev = tail;
            tail.next = node;
            tail = node;
        } else {
            Node tempNode = head;
            for (int i = 0; i < location - 1; i++) {
                tempNode = tempNode.next;
            }

            Node nextNode = tempNode.next;
            tempNode.next = node;
            node.prev = tempNode;
            node.next = nextNode;
            nextNode.prev = node;
        }
        size++;
    }

    public void traverse() {
        if (head != null) {
            Node tempNode = head;
            while (tempNode != null) {
                System.out.print(tempNode.value+"->");
                tempNode = tempNode.next;
            }
            System.out.print("null");
        } else {
            System.out.println("The doubly linked list does not exist");
        }
    }
    public void delete(int location){
        Node node=new Node();
        if (head==null){
            System.out.println("linked list doesnot exist");
        } else if (location==0) {
            head=head.next;
            head.prev=null;
        } else if (location>=size-1) {
            tail=tail.prev;
            tail.next=null;
        }
        else {
            Node tempNode=head;
            for (int i = 0; i < location-1; i++) {
                tempNode=tempNode.next;
            }
            Node nextNode=tempNode.next.next;
            tempNode.next=nextNode;
            nextNode.prev=tempNode;

        }
        size--;
    }
    public void search(int element) {
        Node tempNode = head;
        int index=0;
        while (tempNode!=null){
            if (tempNode.value==element){
                System.out.println("the element are found"+index);
                break;
            }
            tempNode=tempNode.next;
            index++;
        }
    }
}
