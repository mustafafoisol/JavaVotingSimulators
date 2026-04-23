/**
 * The IRBallot class represents a ballot in an Instant-Runoff (IR) voting system.
 * It extends the generic Ballot class and encapsulates a list of votes, where each vote 
 * is represented as an integer. In the context of IR voting, the list can represent 
 * ranked preferences, with each integer indicating the index or preference of a particular 
 * candidate.
 * 
 * The class provides methods to get and set the list of votes, enabling the handling 
 * and manipulation of the ballot's preferences during the IR voting process.
 *
 * @author Sheikh Amir Mostofa Foisol
 * @version 1.0
 */

import java.util.ArrayList;

/**
 * Represents an Instant-Runoff (IR) voting ballot.
 */
public class IRBallot extends Ballot {

    /**
     * A list of integers representing votes.
     */
    private ArrayList<Integer> votes;

    /**
     * Constructs an IRBallot with the specified index.
     *
     * @param index an integer representing the index of the ballot.
     */
    public IRBallot(int index) {
        super(index);
    }

    /**
     * Returns the list of votes on this ballot.
     *
     * @return an ArrayList of integers representing the votes.
     */
    public ArrayList<Integer> getVotes() {
        return votes;
    }

    /**
     * Sets the list of votes on this ballot.
     *
     * @param votes an ArrayList of integers representing the votes to be set.
     */
    public void setVotes(ArrayList<Integer> votes) {
        this.votes = votes;
    }
}
