import java.util.Random;

class SquareThread extends Thread {
    int n;

    SquareThread(int n) {
        this.n = n;
    }

    public void run() {
        System.out.println("Square of " + n + " = " + (n * n));
    }
}

class CubeThread extends Thread {
    int n;

    CubeThread(int n) {
        this.n = n;
    }

    public void run() {
        System.out.println("Cube of " + n + " = " + (n * n * n));
    }
}

class NumberThread extends Thread {
    public void run() {
        Random random = new Random();

        for (int i = 1; i <= 10; i++) {
            int n = random.nextInt(100);

            System.out.println("\nRandom Number = " + n);

            if (n % 2 == 0) {
                new SquareThread(n).start();
            } else {
                new CubeThread(n).start();
            }

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }
}

public class ThreadDemo {
    public static void main(String[] args) {
        new NumberThread().start();
    }
}