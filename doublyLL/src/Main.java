public class Main {
    public static void main(String[] args) {
        DoublyLL doublyLL = new DoublyLL();
        doublyLL.nodecreation(10);
        System.out.println(doublyLL.head.value);
        doublyLL.insertion(0,10);
        doublyLL.insertion(1,20);
        doublyLL.insertion(2,30);
        doublyLL.insertion(4,40);
        doublyLL.insertion(3,50);
        doublyLL.delete(2);
        doublyLL.delete(4);
        doublyLL.search(10);
        doublyLL.search(20);
        doublyLL.traverse();
    }
}