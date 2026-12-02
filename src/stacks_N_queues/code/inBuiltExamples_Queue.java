package stacks_N_queues.code;

import java.util.LinkedList;
import java.util.Queue;

public class inBuiltExamples_Queue {
    public static void main(String[] args) {
        Queue<Integer> queue = new LinkedList<>();
        queue.add(3);
        queue.add(32);
        queue.add(9);
        queue.add(5);
        queue.add(1);
        System.out.println(queue.peek()); // returns first person in the line
        System.out.println(queue.remove()); // remove the first person in the line
        System.out.println(queue);
    }
}
