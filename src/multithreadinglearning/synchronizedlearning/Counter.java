package multithreadinglearning.synchronizedlearning;

public class Counter {
    private int count=0;

    // we can synchronized method or a paricular block in method
    public synchronized   void increment(){
//        synchronized (this){
//            count++;
//        }

        count++;
    }
    public void print(){
        System.out.println(count);
    }
}
