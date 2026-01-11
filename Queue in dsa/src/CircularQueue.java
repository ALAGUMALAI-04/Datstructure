public class CircularQueue {
    int[]arr;
    int topOfQueue;
    int begingOfQueue;
    int size;
    public CircularQueue(int size){
        this.arr=new int[size];
        this.size=size;
        this.topOfQueue=-1;
        this.begingOfQueue=-1;
        System.out.println("the circular queue is created sucessfully" + size);
    }
    //isEmpty
    public boolean isEmpty(){
        if (topOfQueue==-1){
            return true;
        }
        else {
            return false;
        }
    }
public boolean isFull(){
        if (topOfQueue+1==begingOfQueue){
            return true;
        } else if (begingOfQueue==0 && topOfQueue+1==size) {
            return true;

        }
        else {
            return false;
        }
}
public void enQueue(int value){
        if(isFull()){
            System.out.println("the Cqueue is full");
        } else if (isEmpty()) {
            begingOfQueue=0;
            topOfQueue++;
            arr[topOfQueue]=value;
            System.out.println("the value is inserted" + value);
        }
        else {
            if (topOfQueue+1==size){
                topOfQueue=0;
            }
            else {
                topOfQueue++;
            }
            arr[topOfQueue]=value;
            System.out.println("the value are inserted" + value);
        }
}

public int deQueue(){
        if (isEmpty()){
            System.out.println("the cq is empty");
            return -1;
        }
        else {
            int result=arr[begingOfQueue];
            if (begingOfQueue==topOfQueue){
                begingOfQueue=topOfQueue=-1;
            } else if (begingOfQueue+1==size) {
                begingOfQueue=0;
            }
            else {
                begingOfQueue++;
            }
            return result;
        }
}
public int peek(){
        if (isEmpty()){
            System.out.println("the cq is empty");
            return -1;
        }
        else {
            return arr[begingOfQueue];

        }
}
public void delete(){
        arr=null;
    System.out.println("the array is null");
}

}
