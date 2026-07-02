package multithreadinglearning.synchronizedlearning;

public class MyThread extends Thread{
    private Counter counter ;

    MyThread(Counter counter){
        this.counter = counter;
    }
    @Override
    public void run() {
        for(int i = 0;i<1000;i++){
            counter.increment();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Counter myCounter = new Counter();
        MyThread thread1 = new MyThread(myCounter);
        MyThread thread2 = new MyThread(myCounter);
        thread1.start();
        thread2.start();
        thread1.join();
        thread2.join();
        myCounter.print();
    }

}
