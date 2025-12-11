package MyThreads;

import Animals.Animal;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * The AnimalThread class represents a thread that controls the movement and behavior of an animal
 * during a competition. The thread continuously updates the animal's position and energy level
 * until the animal has traveled the required distance. It also manages the start and finish flags
 * to synchronize the competition's progress.
 */
public class AnimalThread implements Runnable {
    private Animal participant;
    private double neededDistance;
    private AtomicBoolean startFlag;
    private AtomicBoolean finishFlag;

    private static final Random RANDOM = new Random();
    private static final int SLEEP_TIME = 1000; // Time in milliseconds, can be adjusted as needed

    /**
     * Constructs an AnimalThread with the specified participant, needed distance, start flag, and finish flag.
     *
     * @param participant    the animal participating in the competition.
     * @param neededDistance the distance the animal needs to travel in the competition.
     * @param startFlag      the flag indicating when the competition should start.
     * @param finishFlag     the flag indicating when the competition has finished.
     */
    public AnimalThread(Animal participant, double neededDistance, AtomicBoolean startFlag, AtomicBoolean finishFlag) {
        this.participant = participant;
        this.neededDistance = neededDistance;
        this.startFlag = startFlag;
        this.finishFlag = finishFlag;
    }

    /**
     * The main logic of the thread that controls the animal's movement.
     * The thread waits for the start flag to be set to true, then begins moving the animal forward,
     * updating its energy, and checking if it has reached the needed distance.
     * Once the animal finishes, the finish flag is set to true and the completion time is recorded.
     */
    @Override
    public void run() {
        // Wait for the start flag to be set to true
        while (!startFlag.get()) {
            synchronized (startFlag) {
                try {
                    startFlag.wait();
                } catch (InterruptedException e) { }
            }
        }

        synchronized (participant) {
            // Move the animal forward until it has traveled the needed distance
            while (participant.getTotalDistance() < neededDistance) {
                Calendar c = Calendar.getInstance(); // automatically set to current time
                c.add(Calendar.HOUR, 1);

                SimpleDateFormat dateFormat = new SimpleDateFormat("HH:mm");

                System.out.println("animal " + participant.getAnimaleName() + " before movement " + dateFormat.format(c.getTime()));
                participant.moveForward();
                System.out.println("animal " + participant.getAnimaleName() + " after movement " + dateFormat.format(c.getTime()));

                participant.setEnergy((int) (participant.getEnergyPerMeter() * participant.getSpeed() + participant.getEnergy()));
                try {
                    Thread.sleep((long) (SLEEP_TIME / participant.getSpeed()));
                } catch (InterruptedException e) { }

                participant.getPan().repaint();
            }

            // Set the finish flag to true and notify all waiting threads
            synchronized (finishFlag) {
                finishFlag.set(true);
                finishFlag.notifyAll();
                participant.setDate(new Date());
            }
        }
    }

    /**
     * Returns the finish flag that indicates whether the animal has completed the competition.
     *
     * @return the finish flag.
     */
    public synchronized AtomicBoolean getFinishFlag() {
        return finishFlag;
    }

    /**
     * Sets the finish flag that indicates whether the animal has completed the competition.
     *
     * @param finishFlag the finish flag to set.
     */
    public synchronized void setFinishFlag(AtomicBoolean finishFlag) {
        this.finishFlag = finishFlag;
    }

    /**
     * Returns the start flag that indicates whether the competition has started.
     *
     * @return the start flag.
     */
    public synchronized AtomicBoolean getStartFlag() {
        return startFlag;
    }

    /**
     * Sets the start flag that indicates whether the competition has started.
     *
     * @param startFlag the start flag to set.
     */
    public synchronized void setStartFlag(AtomicBoolean startFlag) {
        this.startFlag = startFlag;
    }

    /**
     * Returns the animal participating in the competition.
     *
     * @return the animal participating in the competition.
     */
    public synchronized Animal getParticipant() {
        return participant;
    }

    /**
     * Sets the animal participating in the competition.
     *
     * @param participant the animal to set.
     */
    public synchronized void setParticipant(Animal participant) {
        this.participant = participant;
    }
}
