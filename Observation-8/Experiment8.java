package observation;

import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicBoolean;

public class obs8 {

    static AtomicBoolean competitionEnded = new AtomicBoolean(false);

    static class Runner implements Runnable {

        String runnerName;
        int lowerDelay, upperDelay;

        Runner(String runnerName, int lowerDelay, int upperDelay) {
            this.runnerName = runnerName;
            this.lowerDelay = lowerDelay;
            this.upperDelay = upperDelay;
        }

        public void run() {
            try {
                for (int step = 1; step <= 10; step++)
                    Thread.sleep(ThreadLocalRandom.current().nextInt(lowerDelay, upperDelay + 1));
            } catch (InterruptedException e) {
                return;
            }

            System.out.println(runnerName + " Finished!");

            if (competitionEnded.compareAndSet(false, true))
                System.out.println("WINNER: " + runnerName);
        }
    }

    public static void main(String[] args) throws InterruptedException {

        System.out.println("--- Race Starting! ---");

        Thread firstThread = new Thread(new Runner("Runner A", 0, 0));
        Thread secondThread = new Thread(new Runner("Runner B", 0, 0));

        firstThread.start();
        secondThread.start();

        firstThread.join();
        secondThread.join();

        System.out.println("--- Race Finished ---");
        System.out.println("================");  
        System.out.println("KAVINRAJA A R");         
        System.out.println("2117250020194");         
        System.out.println("================"); 
    }
}