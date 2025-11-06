public class MyRunnable implements Runnable {
    final private String name;
    MyRunnable(final String name) {
        this.name = name;
    }

    @Override
    public void run() {
        for (int i = 1; i <= 5; i++) {
            try {
                Thread.sleep(1000);
                System.out.println(this.name);
            } catch (final InterruptedException e) {
                System.out.println("Thread was interrupted");
            }
        }
    }
}
