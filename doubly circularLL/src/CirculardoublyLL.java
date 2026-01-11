public class CirculardoublyLL {
    class Node {
        int value;
        Node next;
        Node prev;
    }
    public int size;
    public Node head;
    public Node tail;
public Node creation(int value) {
    Node node = new Node();
    node.value = value;
    head = node;
    tail = node;
    node.prev = null;
    node.next = null;
    size = 1;
    return head;
}
public void inset(int location,int value){
    Node node=new Node();
    node.value=value;
    if(head==null){
        creation(value);
    } else if (location==0) {
        node.next=head;
        head=node;
        tail.next=head;
        head.prev=tail;
    } else if (location>size-1) {
        node.prev=tail;
        tail.next=node;
        tail=node;
        node.next=head;
    }
    else {
        Node currNode=head;
        for (int i = 0; i < location-1; i++) {
            currNode=currNode.next;
        }
        Node nextnode=currNode.next;
        currNode.next=node;
        node.prev=currNode;
        node.next=nextnode;

    }
    size++;
}
public void traverse(){
    Node tempnode=head;
    for (int i=0;i<size;i++){
        System.out.print(tempnode.value+"->");
        tempnode=tempnode.next;
    }
    System.out.println("null");
}
public void deletion(int location){
    if(head==null){
        System.out.println("list does not exist");
    } else if (location==0) {
        Node headnode=head.next;
        head=headnode;
        tail.next=headnode;
        headnode.prev=tail;
    } else if (location>=size) {
        Node prevnode=tail.prev;
        tail=prevnode;
        prevnode.next=head;
        head.prev=prevnode;
    }
    else {
        Node tempNode=head;
        for (int i=0;i<location-1;i++){
            tempNode=tempNode.next;
        }
        Node temp=tempNode.next.next;
        tempNode.next=temp;
        temp.prev=tempNode;
    }
    size--;
}
public void search(int element){
    Node tempNode=head;
    int index=0;
    while (tempNode!=null){
        if (tempNode.value==element){
            System.out.println("the element is found in the location:" +  index);
            break;
        }
        tempNode=tempNode.next;
        index++;
    }
}
public void Retraverse(){
    Node tempNode=tail;
    for (int i=0;i<size;i++){
        System.out.print(tempNode.value+"->");
        tempNode=tempNode.prev;
    }
    System.out.print("null");
}

}
