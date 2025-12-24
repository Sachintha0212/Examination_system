package concurrent;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {

    public static void main(String[] args) {

        // Number of students (can be increased to 100000+)
        int numberOfStudents = 5000;

        // Create shared statistics object
        SubmissionStats stats = new SubmissionStats();

        // Record system start time
        long systemStartTime = System.nanoTime();

        // Create thread pool
        int threadCount = Runtime.getRuntime().availableProcessors() * 2;
        ExecutorService executor = Executors.newFixedThreadPool(threadCount);

        // Submit tasks
        for (int i = 1; i <= numberOfStudents; i++) {
            executor.submit(new NewSubmissionTask(i, stats));
        }

        // Stop accepting new tasks
        executor.shutdown();

        try {
            // Wait for all submissions to complete
            executor.awaitTermination(30, TimeUnit.MINUTES);
        } catch (InterruptedException e) {
            System.out.println("System interrupted while waiting.");
        }

        // Measure total execution time
        long systemEndTime = System.nanoTime();
        long totalExecutionTimeMs =
                (systemEndTime - systemStartTime) / 1_000_000;

        System.out.println("\n===== SYSTEM EXECUTION TIME =====");
        System.out.println("Total execution time: " + totalExecutionTimeMs + " ms");

        // Display final statistics
        stats.displayResults();
    }
}
