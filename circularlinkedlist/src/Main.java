public class Main {
    public static void main(String[] args) {
circularLL csll=new circularLL();
csll.createcsll(10);
      //  System.out.println(csll.head.value);
        csll.insert(0,60);
        csll.insert(1,20);
        csll.insert(2,30);
        csll.insert(3,40);
        csll.insert(4,50);
        csll.insert(5,80);
        csll.traverse();
       csll.delete(4);
       csll.delete(0);
        csll.traverse();
    }
}