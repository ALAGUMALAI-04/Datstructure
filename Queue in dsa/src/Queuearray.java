public class Queuearray {
    int[]arr;
    int topOfQueue;
    int beginingOfQueue;
    public Queuearray(int size){
        this.arr=new int[size];
        this.topOfQueue=-1;
        this.beginingOfQueue=-1;
        System.out.println("the queue is created with size"+size);
    }
    public boolean isFull(){
        if(topOfQueue==arr.length-1){
            return true;
        }
        else {
            return false;
        }
    }
public boolean isEmpty(){
        if(beginingOfQueue==-1||beginingOfQueue==arr.length){
            return true;
        }
        else {
            return false;
        }
}
public void enQueue(int value){
        if (isFull()){
            System.out.println("the element cannot to be insert");
        } else if (isEmpty()) {
            beginingOfQueue=0;
            topOfQueue++;
            arr[topOfQueue]=value;
            System.out.println("the value sucessfully inserted"+ value);
        } else {
            topOfQueue++;
            arr[topOfQueue]=value;
            System.out.println("the value sucessfully inserted" +value);
        }
}
public int peek(){
        if (isEmpty()){
            System.out.println("the queue is empty");
            return -1;
        }
        else {
            int result=arr[beginingOfQueue];
            return  result;
        }

}
public int deQueue(){
        if (isEmpty()){
            System.out.println("the queue is empty");
            return -1;
        }
        else {
            int result=arr[beginingOfQueue];
            beginingOfQueue--;
            return result;
        }
}
public void delete(){
        arr=null;
    System.out.println("the queue is sucessfully deleted");
}
}
