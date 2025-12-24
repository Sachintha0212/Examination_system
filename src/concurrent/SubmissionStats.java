package concurrent;

import java.util.concurrent.atomic.AtomicInteger;

public class SubmissionStats {

    private final AtomicInteger successfulSubmissions;
    private final AtomicInteger failedSubmissions;
    private final long startTime;

    public SubmissionStats() {
        successfulSubmissions = new AtomicInteger(0);
        failedSubmissions = new AtomicInteger(0);
        startTime = System.nanoTime();
    }

    public void recordSuccess() {
        successfulSubmissions.incrementAndGet();
    }

    public void recordFailure() {
        failedSubmissions.incrementAndGet();
    }

    public void displayResults() {
        long endTime = System.nanoTime();
        long totalTimeMs = (endTime - startTime) / 1_000_000;

        int success = successfulSubmissions.get();
        int failure = failedSubmissions.get();
        int totalStudents = success + failure;

        double successRate = 0;
        if (totalStudents > 0) {
            successRate = (double) success / totalStudents * 100;
        }

        System.out.println("Total time taken: " + totalTimeMs + " ms");
        System.out.println("Total students processed: " + totalStudents);
        System.out.println("Successful submissions: " + success);
        System.out.println("Failed submissions: " + failure);
        System.out.println("Success rate: " + successRate + "%");

    }
}
