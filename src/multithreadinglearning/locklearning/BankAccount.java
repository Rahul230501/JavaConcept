package multithreadinglearning.locklearning;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BankAccount {
    private double balance = 1000;

    private final Lock lock = new ReentrantLock();

    public  void  withdraw(double amount){
        if(amount<0) throw new RuntimeException("Invalid Withdrawal Amount Entered");
        try{
            if(lock.tryLock(1000, TimeUnit.MILLISECONDS)){
                try{
                    if(balance>amount){
                        System.out.println(Thread.currentThread().getName()+" is updating balance");
                        Thread.sleep(500);
                        balance =  balance - amount;
                        System.out.println("Transection completed! \n Available Balance : "+ balance);
                    }else{
                        throw new RuntimeException("Insufficient Amount");
                    }
                } catch (Exception e) {
                    System.out.println(e);
                    Thread.currentThread().interrupt();
                }
                finally {
                    lock.unlock();
                }
            }else{
                System.out.println("Try After Few Minute.......");
            }
        }catch (Exception e){
            Thread.currentThread().interrupt();
            System.out.println(e);
        }
    }
}
