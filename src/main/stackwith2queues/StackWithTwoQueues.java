package stackwith2queues;

import circulararray.ArrayQueue;
import circulararray.Queue;
import stacks.Stack;

import java.util.NoSuchElementException;

/**
 * In class exercise
 */
// Implement a stack (push, pop, empty) with 2 queues and no additional memory
public class StackWithTwoQueues implements Stack {
    private Queue queue1 = new ArrayQueue(100);
    private Queue queue2 = new ArrayQueue(100);

    @Override
    public void push(int elem) {
       // FILL IN CODE:
        queue2.enqueue(elem);

        while (!queue1.empty()) {
            queue2.enqueue(queue1.dequeue());
        }

        queue1 = queue2;
        queue2 = new ArrayQueue(100);
    }

    @Override
    public int pop() {
        if (queue1.empty())
            throw new NoSuchElementException("Empty stack");
        // FILL IN CODE:

        return queue1.dequeue(); // change
    }

    @Override
    public boolean empty() {
        // FILL IN CODE
        return queue1.empty() && queue2.empty(); // change
    }

    @Override
    public int peek() {
        // Do not worry about this one
        throw new UnsupportedOperationException();
    }
}
