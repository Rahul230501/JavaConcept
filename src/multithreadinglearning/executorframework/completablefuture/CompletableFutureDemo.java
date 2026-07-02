package multithreadinglearning.executorframework.completablefuture;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ExecutionException;

public class CompletableFutureDemo {

    public String getFirstName() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return "Rahul";
    }

    public String getLastName(){
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        return "Kumar";
    }


    public static void main(String[] args) throws ExecutionException, InterruptedException {
        long startTime = System.currentTimeMillis();
        CompletableFutureDemo completableFutureDemo = new CompletableFutureDemo();

        CompletableFuture<String> completableFutureFirstName = CompletableFuture.supplyAsync(completableFutureDemo::getFirstName);
        CompletableFuture<String> completableFutureLastName = CompletableFuture.supplyAsync(completableFutureDemo::getLastName);

//        String completeName = completableFutureFirstName.thenCombine(completableFutureLastName,(fn,ln)->fn+" "+ln).get();     // blocking
        String completeName = completableFutureFirstName.thenCombine(completableFutureLastName,(fn,ln)->fn+" "+ln).join(); // blocking

        System.out.println(completeName);
        System.out.println(System.currentTimeMillis()-startTime);

    }
}
