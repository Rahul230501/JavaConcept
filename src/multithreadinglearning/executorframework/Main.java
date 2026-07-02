package multithreadinglearning.executorframework;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {

   public static void main() {

           // 1. Fixed Thread Pool
           ExecutorService executor = Executors.newFixedThreadPool(2);
           for (int i = 1; i <= 16; i++) {
               int taskId = i;
               executor.execute(() -> {
                   System.out.println("Fixed Thread Task " + taskId + "is perform by " + Thread.currentThread().getName());
                   try {
                       Thread.sleep(1000);
                   } catch (InterruptedException e) {
                       Thread.currentThread().interrupt();
                       System.out.println(e);
                   }
               });

           }


           // 2. Cached Thread Pool
           ExecutorService cachedThreadPool = Executors.newCachedThreadPool();
           for (int i = 1; i <= 16; i++) {
               int taskId = i;
               cachedThreadPool.execute(() -> {
                   System.out.println("Cached Thread Task " + taskId + "is perform by " + Thread.currentThread().getName());
                   try {
                       Thread.sleep(1000);
                   } catch (InterruptedException e) {
                       Thread.currentThread().interrupt();
                       System.out.println(e);
                   }
               });
           }


           // 3. Single Thread Executor

           ExecutorService singleThreadExecutor = Executors.newSingleThreadExecutor();
           for (int i = 1; i <= 16; i++) {
               int taskId = i;
               singleThreadExecutor.execute(() -> {
                   System.out.println("Single Thread Task " + taskId + "is perform by " + Thread.currentThread().getName());
                   try {
                       Thread.sleep(1000);
                   } catch (InterruptedException e) {
                       Thread.currentThread().interrupt();
                       System.out.println(e);
                   }
               });
           }


           // 4. Scheduled Thread pool
           ExecutorService scheduledExecutorService = Executors.newScheduledThreadPool(2);
           for (int i = 1; i <= 16; i++) {
               int taskId = i;
               scheduledExecutorService.execute(() -> {
                   System.out.println("Scheduled Thread Task " + taskId + "is perform by " + Thread.currentThread().getName());
                   try {
                       Thread.sleep(1000);
                   } catch (InterruptedException e) {
                       Thread.currentThread().interrupt();
                       System.out.println(e);
                   }
               });
           }


           executor.shutdown();
           cachedThreadPool.shutdown();
           singleThreadExecutor.shutdown();
           scheduledExecutorService.shutdown();

   }
}
