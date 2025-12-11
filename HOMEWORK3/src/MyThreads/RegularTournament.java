package MyThreads;

import Animals.Animal;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * The RegularTournament class represents a regular competition tournament.
 * It manages the setup and execution of the competition, including the creation and management of threads for animals and referees.
 */
public class RegularTournament extends Tournament {
    private Scores scores; // Instance to manage the results of the competition

    /**
     * Constructs a RegularTournament with the specified distance needed for the competition.
     *
     * @param neededDistance the distance that each animal must cover in the competition.
     */
    public RegularTournament(double neededDistance) {
        super(neededDistance);
    }

    /**
     * Sets up the tournament by initializing threads for each animal and referee.
     * Starts the threads for animals and referees to begin the competition.
     * Updates the Scores instance with the results of the competition.
     *
     * @param animals an ArrayList of arrays where each array contains the animals participating in a group.
     */
    @Override
    public void setup(ArrayList<Animal[]> animals) {
        AtomicBoolean startFlag = new AtomicBoolean(true);
        scores = new Scores();

        Thread[] animalThreads = new Thread[animals.size()];
        Thread[] refereeThreads = new Thread[animals.size()];

        for (int i = 0; i < animals.size(); ++i) {
            AtomicBoolean finishFlag = new AtomicBoolean(false);

            animalThreads[i] = new Thread(new AnimalThread(animals.get(i)[0], this.getNeededDistance(), startFlag, finishFlag));
            refereeThreads[i] = new Thread(new Referee("Group " + (i + 1), scores, finishFlag));
        }

        for (int i = 0; i < animals.size(); ++i) {
            animalThreads[i].start();
            refereeThreads[i].start();
        }

        tournamentThread = new TournamentThread(scores, startFlag, animals.size());
        System.out.println("regular");
    }

    /**
     * Returns the Scores instance that manages the results of the tournament.
     *
     * @return the Scores instance.
     */
    public Scores getScores() {
        return scores;
    }
}
