package multithreadinglearning.threadcommunication;

class SharedResource{

    private int data;
    private boolean hasData;

    public synchronized void producer(int value){
        while(hasData){
            try{
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        data = value;
        hasData = true;
        System.out.println(Thread.currentThread().getName()+" producing resource "+data);
        notify();
    }
    public synchronized void consumer(){

        while(!hasData){
            try{
                wait();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        hasData = false;
        System.out.println(Thread.currentThread().getName()+" consuming resource "+data);
        notify();
    }

}

class Consumer implements  Runnable{

    private  final SharedResource sharedResource;

    Consumer(SharedResource sharedResource){
        this.sharedResource = sharedResource;
    }

    @Override
    public void run() {
        for(int i = 0;i<10;i++){
            this.sharedResource.consumer();
        }
    }
}

class Producer implements Runnable{

    private  final SharedResource sharedResource;

    Producer(SharedResource sharedResource){
        this.sharedResource = sharedResource;
    }


    @Override
    public void run() {
        for(int i = 0;i<10;i++){
            sharedResource.producer(i);
        }
    }
}

public class ThreadCommunication {

    public static void main(String[] args) {
        SharedResource sharedResource = new SharedResource();
        Producer producer = new Producer(sharedResource);
        Consumer consumer = new Consumer(sharedResource);

        Thread t1 = new Thread(producer);
        Thread t2 = new Thread(consumer);
        Thread t3 = new Thread();
        t3.start();
//        t1.start();
//        t2.start();

    }
}
