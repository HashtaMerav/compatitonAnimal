package MyThreads;

import java.util.concurrent.atomic.AtomicBoolean;

/**
 * The Referee class represents a referee in the competition who monitors the progress of animals and updates the scores.
 * It implements the Runnable interface to allow for concurrent execution in a separate thread.
 */
public class Referee implements Runnable {
    private final String name;
    private final Scores scores;
    private final AtomicBoolean finishFlag;

    /**
     * Constructs a Referee with the specified name, scores, and finish flag.
     *
     * @param name the name of the referee.
     * @param scores the Scores object to be updated with the results of the competition.
     * @param finishFlag an AtomicBoolean flag indicating when the competition has finished.
     */
    public Referee(String name, Scores scores, AtomicBoolean finishFlag) {
        this.name = name;
        this.scores = scores;
        this.finishFlag = finishFlag;
    }

    /**
     * The main method executed by the referee thread.
     * The referee waits until the finish flag is set to true, indicating that the competition has finished.
     * Once the competition is finished, the referee updates the scores with the results.
     */
    @Override
    public void run() {
        synchronized(this) {
            while(!finishFlag.get()) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        }
        synchronized(scores) {
            scores.add(name);
        }
    }
}
