/**
 * The Candidate class represents a political candidate participating in an election.
 * Each candidate is associated with a name and the name of their political party.
 *
 
 * @author Sheikh Amir Mostofa Foisol
 * @version 1.0
 */
public class Candidate {
	/**
	 * Name of the candidate
	 */
    private String candidateName;
    /**
     * Name of the party the candidate belongs to.
     */
    private String candidatePartyName;
    
    /**
     * Constructs a Candidate object with the specified name and party name.
     *
     * @param name      the name of the candidate
     * @param partyName the name of the candidate's political party
     */
    public Candidate(String name, String partyName) {
        this.candidateName = name;
        this.candidatePartyName = partyName;
    }
    
    /**
     * Getter function for the name of the candidate.
     * 
     * @return the candidate's name.
     */
    public String getCandidateName() {
        return candidateName;
    }

    /**
     * Getter for candidates party name.
     * 
     * @return name of the party the candidate belongs to
     */
    public String getCandidatePartyName() {
        return candidatePartyName;
    }
}
