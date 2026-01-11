public class singlell {
    class Node{
        int value;
        Node next;
        Node(int value){
            this.value=value;
            this.next=null;
        }
    }
    public Node head;
    public Node tail;
    public int size;
    singlell(){
        this.head=null;
        this.tail=null;
        this.size=0;
    }
    public void nodecreation(int nodevalue){
        Node newnode=new Node(nodevalue);
        head=newnode;
        tail=newnode;
        size=1;
    }
    public void insertion(int nodevalue,int location){
        Node newnode=new Node(nodevalue);
        if (head==null){
            nodecreation(nodevalue);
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
    public void delete(int location,int nodevalue){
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
