public class SinglyLL {
    public Node head;
    public Node tail;
    public Node next;
    public int size;
    public void nodecreation(int value){
        Node node=new Node();
        node.value=value;
        head=node;
        tail=node;
        node.next=null;
        size=1;
    }
    public void insertion(int value,int location){
        Node newnode=new Node();
        newnode.value=value;
        if (head==null){
            nodecreation(value);
            return;
        } else if (location==0) {
            newnode.next=head;
            head=newnode;
        } else if (location>=size) {
            tail.next=newnode;
            tail=newnode;
        }
        else {
            Node tempNode=head;
            for (int i = 0; i < location-1; i++) {
                tempNode =tempNode.next;
            }
            newnode.next=tempNode.next;
            tempNode.next=newnode;
        }
        size++;
        System.out.println("inserted"+newnode.value);
    }
    public void traverse() {
        if (head == null) {
            System.out.println("Linked List does not exist");
        } else {
            Node tempNode = head;
            while (tempNode != null) {
                System.out.print(tempNode.value + " -> ");
                tempNode = tempNode.next;
            }
            System.out.println("null");
        }
    }
    public void delete(int location){
        if(head==null){
            System.out.println("list does't exist");
            return;
        } else if (location==0) {
            head=head.next;
            size--;
        } else if (location>=size-1) {
            Node tempNode=head;
            for (int i=0;i<size-2;i++){
                tempNode=tempNode.next;
            }
            if(tempNode==head){
                head=tail=null;
                size=0;
            }
            else {
                tempNode.next=null;
                tail=tempNode;
                size--;
            }

        }
        else {
            Node tempNode=head;
            for (int i = 0; i < location-1; i++) {
                tempNode =tempNode.next;
            }
            tempNode.next=tempNode.next.next;
            size--;
        }

    }
    public boolean search(int searchelement){
        Node tempNode=head;
        int index=0;
        while (tempNode!=null) {
            if (tempNode.value == searchelement) {
                System.out.println("search element founded at location" + index);
                return true;
            }
            tempNode = tempNode.next;
            index++;
        }
        System.out.println("element are not found");
        return false;
    }
    public void deleteentirelist(){
        head=null;
        tail=null;
        size--;
    }
}

