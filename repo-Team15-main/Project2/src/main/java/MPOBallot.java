/**
 * The MPOBallot class represents a ballot in MPO voting system.
 * It extends the Ballot class, adding functionality to track votes for each candidate in the MPO system.
 */
public class MPOBallot extends Ballot {
	/**
	 * Index for the candidate who received the vote.
	 */
    private Integer candidateIndex = -1;

    /**
     * Constructs an MPOBallot with a specified index and number of candidates.
     *
     * @param index the index of the ballot
     */
    public MPOBallot(int index) {
        super(index);
    }

    /**
     * Adds a vote for a specified candidate index.
     *
     * @param candidateIndex the index of the candidate for whom the vote is cast
     */
    public void setCandidateIndex(Integer candidateIndex) {
        this.candidateIndex = candidateIndex;
    }

    /**
     * Retrieves the votes for all candidates on this ballot.
     *
     * @return an array of vote counts corresponding to each candidate
     */
    public int getCandidateVotes() {
        return this.candidateIndex;
    }
}