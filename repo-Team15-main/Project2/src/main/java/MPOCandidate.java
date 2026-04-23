/**
 * The MPOCandidate class represents a candidate in the MPO voting system.
 * This class extends the Candidate class, adding specific properties
 * such as the number of votes received, relevant for the MPO voting system.
 */
public class MPOCandidate extends Candidate {
	/**
	 * Number of votes obtained by this candidate
	 */
    private int voteCount;
    /**
     * Indicates the winning status of the candidate
     */
    public boolean isWinner = false;
    
    /**
     * Constructs an MPOCandidate with a name and party of the candidate.
     *
     * @param name the name of the candidate
     * @param partyName the name of the candidate's party
     */
    public MPOCandidate(String name, String partyName) {
        super(name, partyName);
        this.voteCount = 0;
    }

    /**
     * Adds a specified number of votes to the candidate's total vote count.
     *
     * @param votes the number of votes to add
     */
    public void addVotes(int votes) {
        this.voteCount += votes;
    }

    /**
     * Retrieves the total number of votes received by the candidate.
     *
     * @return the total number of votes received
     */
    public int getVoteCount() {
        return voteCount;
    }
}