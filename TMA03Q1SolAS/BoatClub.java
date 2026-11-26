import java.util.HashSet;

/**
 * A collection of boats within a boat club.
 *
 * @author (Andriele Sales)
 * @version (23/04/2026)
 */
public class BoatClub
{
    // A field that stores the boats. Q1b (i)
    private HashSet<Boat> boats;

    /**
     * Create a new collection of boats.
     * 
     * Q1b (i)
     */
    public BoatClub()
    {
        // initialise boats field. Q1b (i)
        boats = new HashSet<>();
    }

    /**
     * Add a boat to the list of boats.
     * @param boat The Boat to be added to boats.
     * 
     * Q1b (ii)
     */
    public void addBoat(Boat boat)
    {
        boats.add(boat);
    }

    /**
     * Display a string representaion of the boats' collection.
     * 
     * Q1b (iii)
     */
    public void displayBoats() 
    {
        for (Boat boat: boats) {
            System.out.println(boat.toString());
        }
    }

    /**
     * Display the collection size of boats.
     * 
     * Q1b (iv)
     */
    public void boatsSize() 
    {
        System.out.println("The boats collection size is " + boats.size());
    }
}
