import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class SynchronizedCounterExample {

    public static void main(String[] args) throws InterruptedException {
        Counter counter = new Counter();

        ExecutorService executor = Executors.newFixedThreadPool(5);


        for (int i = 0; i < 5; i++) {
            executor.execute(() -> {
                for (int j = 0; j < 1000; j++) {
                    counter.incrementSync();
                }
                System.out.println(Thread.currentThread().getName());
            });
        }

        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);

        System.out.println(counter.getCount());
    }
}

class Counter {
    private int count = 0;


    public synchronized void incrementSync() {
        count++;
    }

    public void incrementSyncBlock() {
        synchronized(this) {
            count++;
        }
    }

    public synchronized int getCount() {
        return count;
    }
}