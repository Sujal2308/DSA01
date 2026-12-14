package Stack;

public class CustomStack {

    private int[] arr;
    private static final int CAPACITY = 10;
    private int pt = -1;

    public CustomStack() {
        super();
    }

    public CustomStack(int size) {
        this.arr = new int[size];
    }

    // ! push operation
    public boolean push(int item) throws Exception {
        if (pt == arr.length - 1) {
            throw new Exception("Stack is full can't insert");
        }
        pt++;
        arr[pt] = item;
        return false;
    }

    // ! pop operation
    public int pop() throws Exception {
        if (pt == -1) {
            throw new Exception("Can't pop from empty stack");
        }
        return arr[pt--];
    }

    // ! peek operation

    public int peek() throws Exception {
        if (pt == -1) {
            throw new Exception("Can't peek to empty stack");
        }
        return arr[pt];
    }

}
