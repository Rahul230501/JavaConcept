package multithreadinglearning.locklearning.deadlock;


class Pen{

    public synchronized void writeWithPenAndPaper(Paper paper){
        System.out.println(Thread.currentThread().getName()+" is using pen "+this+" and try to write");
        paper.finishedWriting();
    }

    public synchronized void finishedWriting(){
        System.out.println(Thread.currentThread().getName()+" finished using pen "+this);
    }
}

class Paper{


    public synchronized void writeWithPaperAndPen(Pen pen){
        System.out.println(Thread.currentThread().getName()+" is using paper "+this+" and try to write");
        pen.finishedWriting();
    }

    public synchronized void finishedWriting(){
        System.out.println(Thread.currentThread().getName()+" finished using paper "+this);
    }

}

public class Main {

    public static void main(String[] args) {
        Paper paper = new Paper();
        Pen pen = new Pen();
        Runnable r1 = () -> paper.writeWithPaperAndPen(pen);
        Runnable r2 = () -> pen.writeWithPenAndPaper(paper);
        Thread t1 = new Thread(r1);
        Thread t2 = new Thread(r2);
        t1.start();
        t2.start();
    }

}
