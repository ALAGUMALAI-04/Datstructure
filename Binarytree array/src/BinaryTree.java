public class BinaryTree {
    String [] arr;
    int lastUsedindex;
    public BinaryTree(int size){
        arr=new String[size+1];
        this.lastUsedindex=0;
        System.out.println("Blan tree of size"+ size +"has beeen created");
    }
    //is full method
    boolean isFull(){
        if(arr.length-1 == lastUsedindex){
            return true;
        }
        else {
            return false;
        }
    }
    // inserted method
    void insert(String value){
        if (! isFull()){
            arr[lastUsedindex+1] =value;
            lastUsedindex++;
            System.out.println("the value is "+value+"been inserted");
        }
        else {
            System.out.println("the BT is full");
        }
    }
    // preorder traversal
    public void preOrder(int index){
        if (index> lastUsedindex){
            return;
        }
        System.out.print(arr[index]+" ->");
        preOrder(index*2);
        preOrder(index*2+1);
    }
    // Inorder traversal
    public void inOrder(int index){
        if (index>lastUsedindex){
            return;
        }
        inOrder(index*2);
        System.out.print(arr[index]+" ");
        inOrder(index*2+1);
    }
    // post order traversal
    public void postOrder(int index){
        if (index>lastUsedindex){
            return;
        }
        preOrder(index*2);
        preOrder(index*2+1);
        System.out.print(arr[index]+"->");
    }
    // level order traversal
    public void levelOrder(){
        for (int i=1;i<=lastUsedindex;i++){
            System.out.print(arr[i]+" ");
        }
    }
    //search method
    public int search(String value){
        for (int i=1;i<=lastUsedindex;i++){
            if(arr[i].equals(value)){
                System.out.println(value +"exixts at the location"+i);
                return i;
            }
        }
        System.out.println(value+"doesnot exixts");
        return -1;
    }
    public void delete(String value){
        int location=search(value);
        if (location == -1){
            return;
        }
        else {
            arr[location]=arr[lastUsedindex];
            lastUsedindex--;
            System.out.println("the node is sucessfully deleted");
        }
    }
    public void deleteBT(){
        try {
            arr=null;
            System.out.println("the bt has sucessfully delted");
        }
        catch (Exception e){
            System.out.println("there was error deleting the tree");
        }
    }
}
