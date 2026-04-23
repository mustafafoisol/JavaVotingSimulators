/**
 * Represents a candidate in an Open Party List voting system.
 * This class extends the Candidate class, adding specific properties
 * such as the number of votes received, party rank, and candidate index.
 *
 * @author Sheikh Amir Mostofa Foisol
 * @version 1.0
 */
public class OPLCandidate extends Candidate {
    /**
     * The number of votes received by the candidate.
     */
	private int numVotes = 0;
    /**
     * The rank of the candidate within their party.
     */
    private int partyRank = 0;
    /**
     * The index of the candidate in the voting list.
     */
    private int candidateIndex;

    /**
     * Constructs an OPLCandidate with a name and party of the candidate.
     *
     * @param name the name of the candidate
     * @param partyName the name of the candidate's party
     */
    public OPLCandidate(String name, String partyName) {
		super(name, partyName);
	}

    /**
     * Sets the number of votes received by the candidate.
     *
     * @param numVotes the number of votes to set
     */
    public void setVotes(int numVotes) {
        this.numVotes = numVotes;
    }

    /**
     * Retrieves the number of votes received by the candidate.
     *
     * @return the number of votes
     */
    public int getVoteCount() {
        return numVotes;
    }

    /**
     * Sets the rank of the candidate within their party.
     *
     * @param partyRank the rank to set
     */
    public void setPartyRank(int partyRank) {
        this.partyRank = partyRank;
    }

    /**
     * Retrieves the rank of the candidate within their party.
     *
     * @return the party rank
     */
    public int getPartyRank() {
        return partyRank;
    }

    /**
     * Retrieves the index of the candidate in the voting list.
     *
     * @return the candidate index
     */
	public int getCandidateIndex() {
		return candidateIndex;
	}

    /**
     * Sets the index of the candidate in the voting list.
     *
     * @param candidateIndex the index to set
     */
	public void setCandidateIndex(int candidateIndex) {
		this.candidateIndex = candidateIndex;
	}

}
