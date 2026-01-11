public class circularLL {
    public Node head;
    public Node tail;
    public int size;
    public Node createcsll(int value){
        head=new Node();
        Node node=new Node();
        node.value=value;
        tail=node;
        head=node;
        size=1;
        return head ;

    }
    public void insert(int location,int value){
        Node node=new Node();
        node.value=value;
        if (head==null){
            createcsll(value);
        } else if (location==0) {
            node.next=head;
            head=node;
            tail.next=head;
            size++;
        } else if (location>=size) {
            tail.next=node;
            tail=node;
            tail.next=head;
        }
        else {
            Node tempNode=head;
            int index=0;
            while (index<location-1){
                tempNode=tempNode.next;
                index++;
            }
            node.next=tempNode.next;
            tempNode.next=node;
        }
        size++;
    }
    public void traverse(){
        if(head != null){
            Node tempNode=head;
            for (int i = 0; i < size; i++) {
                System.out.print(tempNode.value+"->");
                tempNode=tempNode.next;
            }
            System.out.println("\n");

        }
        else {
            System.out.println("list doesnot exist");
        }
    }
    public void delete(int location){
        if(head==null){
            System.out.println("linked list doesnot exist");
            return;
        } else if (location==0) {
            head=head.next;
            tail.next=head;
            size--;
            if(size==0){
                head=tail=null;
                head.next=null;
                tail.next=null;
            }

        } else if (location>=size) {
            Node tempNode=head;
            for (int i=0;i<size-1;i++){
                tempNode=tempNode.next;
            }
            if (tempNode==head){
                head.next=null;
                head=tail=null;
                tail.next=null;
            }
            tempNode.next=head;
            tail=tempNode;
            size--;
        }
        else {
            Node tempNode=head;
            for (int i=0;i<size-1;i++){
                tempNode=tempNode.next;
            }
            tempNode.next=tempNode.next.next;
            size--;
        }

    }


}
