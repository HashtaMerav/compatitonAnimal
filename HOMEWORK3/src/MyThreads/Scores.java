package MyThreads;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

public class Scores {
    private final Map<String, Date> scores;//my queue for strings and dates

    public Scores() {
        // Create a synchronized map for thread-safe access
        this.scores = Collections.synchronizedMap(new HashMap<String, Date>());
    }

    /**
     * Adds the name and current time to the map.
     * @param name The name of the competitor or team
     */
    public void add(String name) {
        synchronized(scores){
            Date date = new Date(System.currentTimeMillis());
            scores.put(name, date);
            System.out.println(name+" successfully added");
        }
    }

    /**
     * Returns all results and times.
     * @return A map of names and times
     */
    public Map<String, Date> getAll(){
        return scores;
    }


}
