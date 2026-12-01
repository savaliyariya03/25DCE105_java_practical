import java.util.LinkedList;
import java.util.Queue;
public class ProducerConsumer {
    static class SharedBuffer {
        private final Queue<Integer> queue = new LinkedList<>();
        private final int capacity;
        public SharedBuffer(int capacity) {
            this.capacity = capacity;
        }
        public synchronized void produce(int value) throws InterruptedException {
            while (queue.size() == capacity) {
                wait();
            }
            queue.add(value);
            System.out.println("Produced: " + value + " | Buffer size: " + queue.size());
            notifyAll();
        }
        public synchronized int consume() throws InterruptedException {
            while (queue.isEmpty()) {
                wait();
            }
            int value = queue.poll();
            System.out.println("Consumed: " + value + " | Buffer size: " + queue.size());
            notifyAll();
            return value;
        }
    }
    public static void main(String[] args) throws InterruptedException {
        final int TOTAL_ITEMS = 10;
        final int BUFFER_CAPACITY = 3;
        SharedBuffer buffer = new SharedBuffer(BUFFER_CAPACITY);
        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= TOTAL_ITEMS; i++) {
                    buffer.produce(i);
                    Thread.sleep(100);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "Producer-Thread");
        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= TOTAL_ITEMS; i++) {
                    buffer.consume();
                    Thread.sleep(250); 
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }, "Consumer-Thread");
        System.out.println("--- Starting Producer-Consumer Coordination ---");
        producer.start();
        consumer.start();
        producer.join();
        consumer.join();
        System.out.println("\nFinished producing and consuming all " + TOTAL_ITEMS + " items with none lost.");
    }
}