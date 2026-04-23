/**
 * The Party class represents a political party in an election.
 * It encapsulates the name of the party and provides a getter to access it.
 * 
 * @author Sheikh Amir Mostofa Foisol
 * @version 1.0
 */

public class Party {
	/**
	 * Name of the party.
	 */
    private String partyName;

    /**
     * Constructs a Party object with the specified party name.
     *
     * @param partyName the name of the political party
     */
    public Party(String partyName) {
        this.partyName = partyName;
    }

    /**
     * Returns the name of the party.
     *
     * @return a string representing the name of the party
     */
    public String getPartyName() {
        return partyName;
    }
}
