public class Main {
    void main(){
        final Thread thread1 = new Thread(new MyRunnable("PING"));
        final Thread thread2 = new Thread(new MyRunnable("PONG"));

        thread1.start();
        thread2.start();

        System.out.println("GAME START");
        try {
            thread2.join();
            thread1.join();
        } catch (final InterruptedException e) {
            System.out.println("Main thread interupted");
        }
        System.out.println("GAME OVER");
    }
}
