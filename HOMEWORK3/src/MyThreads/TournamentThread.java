package MyThreads;

import java.util.Date;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * The TournamentThread class manages the execution of a tournament by coordinating the start of the competition.
 * It signals the start of the tournament and could be extended to handle other tournament-related functionalities.
 */
public class TournamentThread implements Runnable {
    private Scores scores; // The Scores instance that holds the results of the competition
    private AtomicBoolean startSignal; // A flag to signal the start of the tournament
    private int groups; // The number of groups participating in the tournament

    /**
     * Constructs a TournamentThread with the specified Scores, start signal, and number of groups.
     *
     * @param scores the Scores instance that will track the results of the competition
     * @param startSignal an AtomicBoolean used to signal the start of the tournament
     * @param groups the number of groups participating in the tournament
     */
    public TournamentThread(Scores scores, AtomicBoolean startSignal, int groups) {
        this.scores = scores;
        this.startSignal = startSignal;
        this.groups = groups;
    }

    /**
     * The main method that runs in the thread. It manages the starting signal for the tournament.
     * It synchronizes on the startSignal object and notifies all waiting threads to begin the competition.
     */
    @Override
    public void run() {

        synchronized(startSignal) {
            this.startSignal=new AtomicBoolean(true);
            this.notifyAll();
        }

    }

}
