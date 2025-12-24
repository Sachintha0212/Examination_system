package concurrent;

class NewSubmissionTask implements Runnable {

    private final int studentId;
    private final SubmissionStats stats;

    public NewSubmissionTask(int studentId, SubmissionStats stats) {
        this.studentId = studentId;
        this.stats = stats;
    }

    @Override
    public void run() {
        try {
            // Simulate processing time
            Thread.sleep((long) (Math.random() * 100));

            // Simulate success or failure
            if (Math.random() > 0.1) {
                System.out.println("Student " + studentId + ": Submission successful");
                stats.recordSuccess();
            } else {
                throw new Exception("Submission failed");
            }

        } catch (Exception e) {
            System.out.println("Student " + studentId + ": Submission failed");
            stats.recordFailure();
        }
    }
}
