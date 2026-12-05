package createThread;

public class _3_1RunnableImplements {
    public static void main(String[] args) {
        MyTask task1 = new MyTask();
        Thread t1 = new Thread(task1);
        t1.start(); // Invokes run() in new callstack()
    }
}

class MyTask implements Runnable {
    @Override
    public void run() {
        System.out.println("Thread running via Runnable: " + Thread.currentThread().getName());
    }
}

