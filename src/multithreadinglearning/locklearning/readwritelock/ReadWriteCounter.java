package multithreadinglearning.locklearning.readwritelock;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public class ReadWriteCounter {
    private int count = 0;

    private final ReadWriteLock lock = new ReentrantReadWriteLock();

    private final Lock readLock = lock.readLock();

    private final Lock writeLock = lock.writeLock();

    public void increment(){
        writeLock.lock();
        try{
            count++;
        }finally {
            writeLock.unlock();
        }
    }

    public int getCount(){
        readLock.lock();        // multiple tread acquire this lock if write lock is not acquire by other thread
        try {
            return count;
        }finally {
            readLock.unlock();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        ReadWriteCounter readWriteCounter = new ReadWriteCounter();

        Runnable reader = ()->{
            for(int i = 0;i<10;i++){
                System.out.println(Thread.currentThread().getName()+"reading count and count value is"+ readWriteCounter.getCount());
            }
        };
        Runnable writer = ()->{
            for(int i = 0;i<10;i++){
                readWriteCounter.increment();
                System.out.println(Thread.currentThread().getName()+"writing count ");
            }
        };


        Thread t1 = new Thread(writer);
        t1.start();
        Thread t2 = new Thread(reader);
        t2.start();
        Thread t3 = new Thread(reader);
        t3.start();

        t1.join();
        

        System.out.println(readWriteCounter.count);
    }






}
