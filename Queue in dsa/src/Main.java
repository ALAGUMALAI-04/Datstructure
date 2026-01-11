public class Main {
    public static void main(String[] args) {
Queuearray queuearray=new Queuearray(5);
/*boolean result=queuearray.isFull();
        System.out.println(result);
        queuearray.enQueue(10);
        queuearray.enQueue(20);
        queuearray.enQueue(30);
        queuearray.enQueue(40);
        queuearray.enQueue(50);
        int peekval=queuearray.peek();
        int resultdequeue=queuearray.deQueue();
        System.out.println(resultdequeue);
        queuearray.delete();
        System.out.println(peekval);*/
        CircularQueue cq=new CircularQueue(6);
        boolean res=cq.isFull();
            System.out.println(res);
            boolean res1= cq.isEmpty();
            System.out.println(res1);
            cq.enQueue(10);
        cq.enQueue(20);
        cq.enQueue(30);
        cq.enQueue(40);
        cq.enQueue(50);
        cq.enQueue(80);
     /*   cq.enQueue(70);
        cq.enQueue(12);
        cq.enQueue(23);
        int result=cq.peek();
        System.out.println(result);
        int dequeue=cq.deQueue();
        System.out.println(dequeue);
        int dequeue1=cq.deQueue();
        System.out.println(dequeue1);
        cq.enQueue(65);
        int peekresult=cq.peek();
        System.out.println(peekresult);
        int dequeue2=cq.deQueue();
        System.out.println(dequeue2);
cq.delete();
      //  int resultpeek= cq.peek();
      //  System.out.println(resultpeek);*/
        SinglyLL ll=new SinglyLL();
        ll.nodecreation(2);
        System.out.println(ll.head.value);
        ll.insertion(20,0);
QueueLinkedList queueLinkedList=new QueueLinkedList();
boolean result= queueLinkedList.isEmpty();
            System.out.println(result);
            queueLinkedList.enQueue(10,0);
            queueLinkedList.enQueue(20,1);
            queueLinkedList.enQueue(30,4);
            queueLinkedList.enQueue(40,5);
            queueLinkedList.enQueue(50,3);
            queueLinkedList.isEmpty();
        System.out.println(ll.head.value);
        ll.traverse();
        queueLinkedList.traverse();
      int dequeue=  queueLinkedList.deQueue();
        System.out.println(dequeue);
        queueLinkedList.delete();
        int val=queueLinkedList.peek();
        System.out.println(val);


    }
}