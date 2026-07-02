package multithreadinglearning.executorframework;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public class ThreadPoolExecutorDemo {

    static void main() {
        try (ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2,
                3,
                10,
                TimeUnit.SECONDS,
                new ArrayBlockingQueue<>(2))) {
            for (int i = 0; i < 5; i++) {
                int taskId = i;
                threadPoolExecutor.execute(() -> {
                    System.out.println("Task " + taskId + " is performed by " + Thread.currentThread().getName());
                    try {
                        Thread.sleep(2000);
                    } catch (Exception e) {
                        System.out.println(e);
                        Thread.currentThread().interrupt();
                    }
                });
            }

            threadPoolExecutor.shutdown();
        }

    }
}
