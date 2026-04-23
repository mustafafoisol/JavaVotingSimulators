import java.util.ArrayList;

/**
 * Represents a party in an Open Party List voting system.
 * This class extends the Party class, adding specific properties
 * such as the number of seats allocated, remaining votes, and the list of candidates.
 *
 * @author Sheikh Amir Mostofa Foisol
 * @version 1.0
 */
public class OPLParty extends Party {
    /**
     * The number of seats allocated to the party.
     */
	private int seatsAllocated;
    /**
     * The number of votes that did not contribute to a seat allocation.
     */
    private int remainingVotes;
    /**
     * The number of candidates that the party has.
     */
    private int noOfCandidates;
    /**
     * The list of candidates belonging to the party.
     */
    private ArrayList<OPLCandidate> candidates;

    /**
     * Constructs an OPLParty with a specified name and list of candidates.
     * Initializes the number of seats allocated to zero and calculates the number of candidates.
     *
     * @param partyName  the name of the party
     * @param candidates the list of OPLCandidates representing party members
     */
	public OPLParty(String partyName, ArrayList<OPLCandidate> candidates) {
        super(partyName);
        this.candidates = candidates;
        this.seatsAllocated = 0;
        this.noOfCandidates = candidates.size();
	}

    /**
     * Adds a specified number of seats to the party's total allocated seats.
     *
     * @param n the number of seats to add
     */
    public void addSeats(int n) {
        // Implement the logic to group candidates
        seatsAllocated += n;
    }

    /**
     * Retrieves the number of seats allocated to the party.
     *
     * @return the number of allocated seats
     */
    public int getAllocatedSeatsCount() {
        // Implement the logic to distribute ballots
        return seatsAllocated;
    }

    /**
     * Retrieves the number of candidates that the party has.
     *
     * @return the number of candidates
     */
    public int getNumCandidates() {
        // Implement the logic to allocate seats
        return noOfCandidates;
    }

    /**
     * Retrieves the list of candidates belonging to the party.
     *
     * @return the list of OPLCandidates
     */
    public ArrayList<OPLCandidate> getCandidates() {
        return candidates;
    }

    /**
     * Sets the number of remaining votes after seat allocation.
     *
     * @param n the number of remaining votes
     */
    public void setRemainingVotes(int n) {
        remainingVotes = n;
    }

    /**
     * Retrieves the number of remaining votes after seat allocation.
     *
     * @return the number of remaining votes
     */
    public int getRemainingVotes() {
        return remainingVotes;
    }
}
