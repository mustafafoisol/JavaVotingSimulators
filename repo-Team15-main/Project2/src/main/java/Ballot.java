/**
 * The Ballot class represents a ballot in an election, identified by a unique index.
 * This class provides functionality to create a ballot and retrieve its index.
 * 
 * @author Sheikh Amir Mostofa Foisol
 * @version 1.0
 */
public class Ballot {
	/**
	 * Index of the ballot
	 */
    private int index;

    /**
     * Constructs a Ballot object with the specified index.
     *
     * @param index the unique identifier of the ballot
     */
    public Ballot(int index) {
        this.index = index;
    }

    /**
     * Returns the index of this ballot.
     *
     * @return the unique identifier of this ballot
     */
    public int getIndex() {
        return index;
    }
}
