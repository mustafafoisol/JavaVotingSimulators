/**
 * The IRCandidate class represents a candidate in an Instant Runoff Voting (IRV) system.
 * It extends the generic Candidate class and adds properties and methods specific to IRV,
 * such as the candidate's index, running status, list of ballots, vote count, and current rank.
 * The class provides methods to manipulate and retrieve these properties, allowing for the
 * efficient handling of the IRV election process.
 *
 * @author Sheikh Amir Mostofa Foisol
 * @version 1.0
 */

import java.util.ArrayList;

/**
 * Represents a candidate in an Instant Runoff voting system.
 * Extends the {@code Candidate} class by adding properties and methods
 * specific to the Instant Runoff voting process.
 */
public class IRCandidate extends Candidate {

    /**
     * Constructor that initializes an {@code IRCandidate} with a name and party name.
     *
     * @param name      the name of the candidate
     * @param partyName the party name of the candidate
     */
    public IRCandidate(String name, String partyName) {
        super(name, partyName);
    }

    /**
     * Initial candidate index;
     */
    private int index = -1;
    /**
     * Initial running status of candidate
     */
    private boolean isRunning = false;
    /**
     * ArrayList to store all the ballots
     */
    private ArrayList<Ballot> ballots = new ArrayList<>();
    /**
     * No of ballots received by the candidate
     */
    private Integer voteCount = 0;
    /**
     * Current ranking of the candidate
     */
    private int currentRank;

    /**
     * Sets the index of the candidate.
     *
     * @param index the index to be set
     */
    public void setIndex(int index) {
        this.index = index;
    }

    /**
     * Returns the index of the candidate.
     *
     * @return the candidate's index
     */
    public int getIndex() {
        return index;
    }

    /**
     * Sets the running status of the candidate.
     *
     * @param isRunning the running status to be set
     */
    public void setIsRunning(boolean isRunning) {
        this.isRunning = isRunning;
    }

    /**
     * Returns the running status of the candidate.
     *
     * @return {@code true} if the candidate is running, otherwise {@code false}
     */
    public boolean getIsRunning() {
        return isRunning;
    }

    /**
     * Adds a ballot to the candidate's list of ballots and increments the vote count.
     *
     * @param ballot the ballot to be added
     */
    public void addBallot(Ballot ballot) {
        ballots.add(ballot);
        voteCount += 1;
    }

    /**
     * Returns the list of ballots associated with the candidate.
     *
     * @return an {@code ArrayList} of ballots
     */
    public ArrayList<Ballot> getBallots() {
        return ballots;
    }

    /**
     * Sets the current rank of the candidate.
     *
     * @param currentRank the rank to be set
     */
    public void setCurrentRank(int currentRank) {
        this.currentRank = currentRank;
    }

    /**
     * Returns the current rank of the candidate.
     *
     * @return the candidate's current rank
     */
    public int getCurrentRank() {
        return currentRank;
    }

    /**
     * Returns the count of votes associated with the candidate.
     *
     * @return the candidate's vote count
     */
    public int getVoteCount() {
        return voteCount;
    }
}
