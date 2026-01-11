public class Main {
    public static void main(String[] args) {
CirculardoublyLL circulardoublyLL=new CirculardoublyLL();
circulardoublyLL.creation(10);
        System.out.println(circulardoublyLL.head.value);
        circulardoublyLL.inset(1,20);
        circulardoublyLL.inset(2,30);
        circulardoublyLL.inset(3,40);
        circulardoublyLL.inset(2,50);
        circulardoublyLL.traverse();
        circulardoublyLL.deletion(3);
        circulardoublyLL.deletion(2);
        circulardoublyLL.traverse();
circulardoublyLL.search(10);
circulardoublyLL.Retraverse();
    }
}