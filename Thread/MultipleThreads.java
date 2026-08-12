package Thread;

public class MultipleThreads implements Runnable {
    String task;
    MultipleThreads(String task) {
        this.task = task;
    }

    public void run() {
        for(int i=1; i<=5; i++) {
            System.out.println(task +" "+ i);
            try {
                Thread.sleep(1000);
            } catch (Exception e) {
                System.out.println(e);
            }
        }
    }

    public static void main(String[] args) {
        Thread nThread = Thread.currentThread();
        System.out.println("Name of the thread: " + nThread.getName());
        MultipleThreads m = new MultipleThreads("Hello Java");
        Thread t1 = new Thread(m);
        Thread t2 = new Thread(m);
        Thread t3 = new Thread(m);
        t1.start();
        t2.start();
        t3.start();
        int count = Thread.activeCount();
        System.out.println("Number of active threads: " + count);
    }
}
