package stacks_N_queues.code;

import java.util.ArrayDeque;
import java.util.Deque;

public class deque_InBuilt {
    public static void main(String[] args) {
        Deque<Integer> deque = new ArrayDeque<>();
        deque.add(42);
        deque.addLast(2);
        System.out.println(deque);
    }
}
