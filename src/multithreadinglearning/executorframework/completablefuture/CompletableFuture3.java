package multithreadinglearning.executorframework.completablefuture;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executors;

public class CompletableFuture3 {
    static void main() throws InterruptedException, ExecutionException {
        CompletableFuture<Integer> completableFuture = CompletableFuture.supplyAsync(()->{
            try{
                Thread.sleep(2000);
            }catch (Exception e){
                System.out.println(e);
                Thread.currentThread().interrupt();;
            }
            return 10;
        });
        completableFuture.thenApply((a)->a*10).thenAccept(System.out::println);
        completableFuture.get();

        CompletableFuture<Integer> completableFuture1 = CompletableFuture.supplyAsync(()->10, Executors.newScheduledThreadPool(2));
        completableFuture1.thenAccept(System.out::println);
    }
}
