package w9.collections;

import java.util.ArrayDeque;
import java.util.Comparator;
import java.util.Deque;
import java.util.PriorityQueue;
import java.util.Queue;

public class QueueDemo {
    static class Task {
        private final String name;
        private final int priority;              // 1 = the most urgent

        Task(String name, int priority) {
            this.name = name;
            this.priority = priority;
        }

        String getName() { return name; }
        int getPriority() { return priority; }
    }

    public static void main(String[] args) {
        Queue<String> queue = new ArrayDeque<>();            // FIFO
        queue.offer("first");
        queue.offer("second");
        System.out.println(queue.poll() + " " + queue.peek());   // first second

        Deque<String> stack = new ArrayDeque<>();            // LIFO: instead of Stack
        stack.push("bottom");
        stack.push("top");
        System.out.println(stack.pop() + " " + stack.size());    // top 1

        Queue<Task> tasks = new PriorityQueue<>(Comparator.comparingInt(Task::getPriority));
        tasks.add(new Task("write slides", 2));
        tasks.add(new Task("fix bug", 1));
        tasks.add(new Task("coffee", 3));
        while (!tasks.isEmpty()) {
            System.out.print(tasks.poll().getName() + "; ");    // by priority
        }
        System.out.println();                    // fix bug; write slides; coffee;
        System.out.println(queue.poll() + " " + queue.poll());   // second null
    }
}
