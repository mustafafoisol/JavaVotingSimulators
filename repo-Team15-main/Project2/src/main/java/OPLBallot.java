/**
 * Represents a ballot in an Open Party List voting system.
 * Each OPLBallot is associated with a candidate by an ID (index).
 *
 * @author Sheikh Amir Mostofa Foisol
 * @version 1.0
 */
public class OPLBallot extends Ballot {
	/**
	 * The ID of the candidate on the ballot.
	 * A value of -1 indicates that no candidate has been associated with this ballot.
	 */
	private int candidateId = -1;

	/**
	 * Constructs an OPLBallot with a specified index.
	 *
	 * @param index the index of the ballot
	 */
	public OPLBallot(int index) {
		super(index);
	}

	/**
	 * Retrieves the candidate ID associated with this ballot.
	 *
	 * @return the candidate ID
	 */
	public int getCandidateId() {
		return candidateId;
	}

	/**
	 * Sets the candidate ID for this ballot.
	 *
	 * @param candidateId the ID of the candidate
	 */
	public void setCandidateId(int candidateId) {
		this.candidateId = candidateId;
	}
}
