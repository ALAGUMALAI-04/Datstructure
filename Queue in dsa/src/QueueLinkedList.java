public class QueueLinkedList {
    SinglyLL list;
    public QueueLinkedList(){
        list=new SinglyLL();
        System.out.println("the linked list is created sucessfully");
    }
    public boolean isEmpty(){
        if(list.head==null){
            return true;
        }
        else {
            return false;
        }
    }
    public void enQueue(int value,int location){
        list.insertion(value,location);
        System.out.println(value);
    }
    public int deQueue(){
        int value=-1;
        if (isEmpty()){
            System.out.println("the queue is empty");
            return -1;
        }
        else {
            value=list.head.value;
            list.delete(0);
            return value;

        }
    }
    public void traverse(){
        list.traverse();
    }
    public int peek(){
        if (isEmpty()){
            System.out.println("the cq is empty");
            return -1;
        }
        else {
            int val=list.head.value;
            return val;
        }
    }
    public void delete(){
        list=null;
        System.out.println("the list is deleted sucessfully");
    }
}
