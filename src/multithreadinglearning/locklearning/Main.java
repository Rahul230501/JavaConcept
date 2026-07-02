package multithreadinglearning.locklearning;

public class Main {

    public static void main(String[] args) {
        BankAccount sbi = new BankAccount();
        Runnable task = (()->{
            sbi.withdraw(400);
        });

        Thread t1 = new Thread(task,"Agent1");
        Thread t2 = new Thread(task,"Agent2");
        t1.start();
        t2.start();
    }
}
