import org.w3c.dom.Node;

public class Main {
    public static void main(String[] args) {
        singlell obj = new singlell();
        obj.nodecreation(10);
        obj.insertion(10, 0);
        obj.insertion(1, 2);
        obj.insertion(2, 1);
        obj.insertion(3, 5);
        obj.insertion(4, 3);
        obj.delete(2,1);
        obj.search(3);
        //obj.deleteentirelist();
        obj.traverse();
    }

}