package multithreadinglearning.executorframework.future;

import java.util.concurrent.*;

public class FutureDemo {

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
        FutureDemo futureDemo = new FutureDemo();

        Callable<String> firstNameCall = futureDemo::getFirstName;
        Callable<String> secondNameCall = futureDemo::getLastName;

        ExecutorService executorService = Executors.newFixedThreadPool(2);

        Future<String> firstNameFuture = executorService.submit(firstNameCall);
        Future<String> lastNameFuture = executorService.submit(secondNameCall);

        String firstName = firstNameFuture.get(); //blocking
        String lastName= lastNameFuture.get();    // blocking

//        String firstName = futureDemo.getFirstName();   // synchronous & blocking
//        String lastName = futureDemo.getLastName();  // synchronous & blocking

        String fullName = firstName +" "+ lastName;
        System.out.println(fullName);
        System.out.println(System.currentTimeMillis()-startTime);
    }
}
