package createThread;
public class _2ThreadExtendsExample {
    public static void main(String[] args){
        Thread t1 = new MyThread();
        // t1.run(); // doesn't spawn new thread
        t1.start(); // spawns new thread to run concurrently with main()
    }
}

class MyThread extends Thread {
    @Override
    public void run(){
        for(int i=0;i<=5;i++){
            System.out.println("Thread: "+i);
        }
    }
}
