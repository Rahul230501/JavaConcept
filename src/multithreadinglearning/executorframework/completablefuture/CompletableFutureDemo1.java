package multithreadinglearning.executorframework.completablefuture;

import java.util.concurrent.CompletableFuture;

public class CompletableFutureDemo1 {
    public String getName(){
        System.out.println("GetName Method :"+Thread.currentThread().getName());
        try{
            Thread.sleep(2000);
        } catch (Exception e) {
            Thread.currentThread().interrupt();
        }
        return "Rahul Kumar";
    }

    public static void main(String[] args) {
        System.out.println("Main Method :"+Thread.currentThread().getName());
        CompletableFutureDemo1  completableFutureDemo1= new CompletableFutureDemo1();
//        CompletableFuture.supplyAsync(completableFutureDemo1::getName)
//                .thenApply(String::toUpperCase)
//                .thenAccept(System.out::println);

        CompletableFuture.supplyAsync(completableFutureDemo1::getName)
                .whenComplete((a,b)-> System.out.println(b));
        // non-blocking
        System.out.println("Done.......");

        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
