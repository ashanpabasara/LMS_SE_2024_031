
package lms;

public class RaceDemo {

    static volatile int unsafeCount = 0;
    static int safeCount = 0;

    // Synchronized method prevents simultaneous updates
    public static synchronized void safeIncrement() {
        safeCount++;
    }

    public static void main(String[] args) throws InterruptedException {

        Thread t1 = new Thread(() -> {
            for (int i = 0; i < 1_000_000; i++) {
                unsafeCount++;
                safeIncrement();
            }
        });

        Thread t2 = new Thread(() -> {
            for (int i = 0; i < 1_000_000; i++) {
                unsafeCount++;
                safeIncrement();
            }
        });

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Expected: 2000000");
        System.out.println("Unsynchronized: " + unsafeCount);
        System.out.println("Synchronized: " + safeCount);
    }
}
