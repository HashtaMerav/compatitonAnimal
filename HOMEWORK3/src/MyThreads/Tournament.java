package MyThreads;

import Animals.Animal;

import java.util.ArrayList;

/**
 * The Tournament class represents an abstract base class for different types of competitions.
 * It manages the common properties and operations for a tournament, including the distance needed for the competition.
 */
public abstract class Tournament {
    protected TournamentThread tournamentThread; // The thread managing the tournament
    private double neededDistance; // Distance required for the competition

    /**
     * Constructs a Tournament with the specified distance needed for the competition.
     *
     * @param neededDistance the distance that each animal must cover in the competition.
     */
    public Tournament(double neededDistance) {
        this.neededDistance = neededDistance;
    }

    /**
     * Abstract method to set up the specifics of the tournament.
     * Subclasses should implement this method to initialize the tournament with the given animals.
     *
     * @param animals a list of arrays, where each array represents a group of animals participating in the tournament.
     */
    protected abstract void setup(ArrayList<Animal[]> animals);

    /**
     * Gets the TournamentThread instance that manages the tournament.
     *
     * @return the TournamentThread instance
     */
    public TournamentThread getTournamentThread() {
        return tournamentThread;
    }

    /**
     * Gets the distance needed for the competition.
     *
     * @return the distance required for the competition
     */
    public double getNeededDistance() {
        return neededDistance;
    }
}
