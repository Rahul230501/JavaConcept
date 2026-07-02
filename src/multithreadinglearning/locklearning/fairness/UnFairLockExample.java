package multithreadinglearning.locklearning.fairness;

import java.util.Random;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class UnFairLockExample {
    private final Lock lock = new ReentrantLock(true);   // this parameter show fairness of locking

    public void accessResource(){
        System.out.println(Thread.currentThread().getName()+" is ready to access");
        lock.lock();
       try{
           System.out.println(Thread.currentThread().getName()+" try to acquired lock");
           Random r = new Random();
           Thread.sleep(r.nextInt(500));
       }catch (InterruptedException e) {
           Thread.currentThread().interrupt();
       }finally {
           System.out.println(Thread.currentThread().getName()+" releasing lock");
           lock.unlock();
       }
    }

    public static void main(String[] args) {
        UnFairLockExample unFairLockExample = new UnFairLockExample();
        Runnable  runnable  = unFairLockExample::accessResource;
        Thread t1 = new Thread(runnable,"Thread1");
        Thread t2 = new Thread(runnable,"Thread2");
        Thread t3 = new Thread(runnable,"Thread3");
        Thread t4 = new Thread(runnable,"Thread4");
        Thread t5 = new Thread(runnable,"Thread5");
        Thread t6 = new Thread(runnable,"Thread6");
        t1.start();
        t2.start();
        t3.start();
        t4.start();
        t5.start();
        t6.start();
    }
}
