import java.util.concurrent.*;

public class ExecutorExample {
    public static void main(String[] args) throws Exception {
        ExecutorService pool = Executors.newFixedThreadPool(2);

        Future<Integer> netice = pool.submit(() -> 5 * 5);
        System.out.println("Nəticə: " + netice.get());

        pool.shutdown();
    }
}
