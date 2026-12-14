// Link : https://leetcode.com/problems/implement-queue-using-stacks/
package Stack;

import java.util.Stack;

public class ImplementQueueUsingStack {

    Stack<Integer> s1, s2;

    public void MyQueue() {
        s1 = new Stack<>();
        s2 = new Stack<>();
    }

    public void push(int x) {
        if (!s2.isEmpty()) {
            while (!s2.isEmpty()) {
                s1.push(s2.pop());
            }
        }

        s1.push(x);
    }

    public int pop() {

        if (s2.isEmpty()) {
            while (!s1.isEmpty()) {
                s2.push(s1.pop());
            }
        }

        return s2.pop();

    }

    public int peek() {
        if (s2.isEmpty()) {
            while (!s1.isEmpty()) {
                s2.push(s1.pop());
            }
        }

        return s2.peek();
    }

    public boolean empty() {
        if (s2.isEmpty() && s1.isEmpty()) {
            return true;
        }
        return false;
    }

}
