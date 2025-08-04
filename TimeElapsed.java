public class TimeElapsed {
    public static void main(String[] args) throws InterruptedException {
        Thread.sleep(3000); // simulate wait
        long now = System.currentTimeMillis();
        System.out.println("Seconds elapsed: " + (now - Timer.startTime) / 1000);
    }
}