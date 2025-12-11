package MyThreads;

import Animals.Animal;
import Mobility.Point;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

import static Graphics.AddCompetitionDialog.getSelectedCompetitionType;

/**
 * The CourierTournament class represents a specific type of tournament where groups of animals compete in a relay race.
 * The class extends the abstract Tournament class and implements the setup method to initialize the tournament with the
 * appropriate animal threads and referees for each group.
 */
public class CourierTournament extends Tournament {

    /**
     * Constructs a CourierTournament with the specified needed distance for the competition.
     *
     * @param neededDistance the total distance that each group of animals needs to cover in the tournament.
     */
    public CourierTournament(double neededDistance) {
        super(neededDistance);
    }

    /**
     * Sets up the tournament by initializing and starting threads for each animal and referee in the competition.
     * The method divides the needed distance equally among the animals in each group, starts the threads to move
     * the animals, and manages their positions based on the type of competition (terrestrial or otherwise).
     *
     * @param animals an ArrayList of Animal arrays, where each array represents a group of animals in the tournament.
     */
    @Override
    public void setup(ArrayList<Animal[]> animals) {
        Scores scores = new Scores();
        Thread[][] animalsThread = new Thread[animals.size()][];
        Thread[] refereeThread = new Thread[animals.size()];

        for (int i = 0; i < animals.size(); ++i) {
            AtomicBoolean startFlag = new AtomicBoolean(true);
            animalsThread[i] = new Thread[animals.get(i).length];
            AtomicBoolean[] flags = new AtomicBoolean[animals.get(i).length];

            for (int j = 0; j < flags.length; ++j) {
                flags[j] = new AtomicBoolean(false);
            }
            System.out.println(flags[0]);

            animalsThread[i][0] = new Thread(new AnimalThread(animals.get(i)[0], this.getNeededDistance() / animals.get(i).length, startFlag, flags[0]));
            animalsThread[i][0].start();

            if (getSelectedCompetitionType().equals("Terrestrial")) {
                if (animals.get(i).length == 2) {
                    animals.get(i)[1].setLocation(new Point(1795, 806));
                    animals.get(i)[1].setOrien(Animal.Orientation.valueOf("WEST"));
                } else {
                    animals.get(i)[1].setLocation(new Point(1718, 30));
                    animals.get(i)[2].setLocation(new Point(985, 806));
                }
            }

            for (int j = 1; j < animals.get(i).length; ++j) {
                if (getSelectedCompetitionType().equals("Terrestrial")) {
                    animalsThread[i][j] = new Thread(new AnimalThread(animals.get(i)[j], this.getNeededDistance() / animals.get(i).length, flags[j - 1], flags[j]));
                    animalsThread[i][j].start();
                } else {
                    animals.get(i)[j].getLocation().setX((int) (animals.get(i)[j - 1].getLocation().getX() + this.getNeededDistance() / animals.get(i).length));
                    animalsThread[i][j] = new Thread(new AnimalThread(animals.get(i)[j], this.getNeededDistance() / animals.get(i).length, flags[j - 1], flags[j]));
                    animalsThread[i][j].start();
                }
            }

            refereeThread[i] = new Thread(new Referee("Group " + (i + 1), scores, flags[animals.get(i).length - 1]));
        }

        tournamentThread = new TournamentThread(scores, new AtomicBoolean(true), animals.size());
    }
}
