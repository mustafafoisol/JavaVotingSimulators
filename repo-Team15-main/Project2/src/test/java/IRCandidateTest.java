import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeAll;

/**
 * Test class for IRCandidate.
 *
 * @author Yanting Chi (chi00068)
 */
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class IRCandidateTest {
	/**
	 * Initial candidate index
	 */
	private final int index=1;
    /**
     * Candidate object used for testing
     */
	private IRCandidate IRCandidate;
	/**
	 * Initial candidate name
	 */
    private final String candidateName = "Yanting Chi";
    /**
     * Initial candidate party name
     */
    private final String partyName = "C Party";
    /**
     * Ballot object for testing
     */
    private final Ballot ballot = new Ballot(1);

    /**
     * Sets up the test environment before each test.
     */
    @BeforeAll
    void setUp() {
        IRCandidate = new IRCandidate(candidateName, partyName);
    }


    /**
     * Tests the constructor of the IRCandidate class.
     */

    @Test
    public void testIRCandidateConstructor() {
        assertEquals( candidateName, IRCandidate.getCandidateName(),"Party name should be set by the constructor");
        assertEquals( partyName, IRCandidate.getCandidatePartyName(),"Party name should be set by the constructor");
        assertEquals(index, IRCandidate.getIndex(),"Initial index count should be zero");
        assertEquals( false, IRCandidate.getIsRunning(),"Initial isrunning status should be false");
        assertEquals(0, IRCandidate.getVoteCount(),"Initial votecount should be 0");
    }

        /**
     * Tests the setIndex and getIndex methods.
     */
    @Test
    public void testIndex() {
        IRCandidate.setIndex(index);
        assertEquals( index, IRCandidate.getIndex(),"Vote count should match the number set");
    }
    /**
     * Tests the setIsRunning and getIsRunning methods.
     */
    @Test
    public void testIsRunning() {
        // Test setIsRunning method
        IRCandidate.setIsRunning(true);
        assertEquals( true, IRCandidate.getIsRunning(),"isRunning status should be true");

        IRCandidate.setIsRunning(false);
        assertEquals( false, IRCandidate.getIsRunning(),"isRunning status should be false");
    }

    /**
     * Tests the addBallot and getBallot methods.
     */
    @Test
    public void testBallot() {
        // Test addBallot method
        IRCandidate.addBallot(ballot);
        assertEquals( ballot, IRCandidate.getBallots().get(0),"Ballot should be added to the candidate's list of ballots");

        IRCandidate.addBallot(ballot);
        assertEquals( ballot, IRCandidate.getBallots().get(1),"Ballot should be added to the candidate's list of ballots");
    }

    /**
     * Tests the setCurrentRank and getCurrentRank methods.
     */
    @Test
    public void testRank() {
        // Test setCurrentRank method
        IRCandidate.setCurrentRank(1);
        assertEquals( 1, IRCandidate.getCurrentRank(),"Current rank should be set to 1");

        IRCandidate.setCurrentRank(2);
        assertEquals(2, IRCandidate.getCurrentRank(),"Current rank should be set to 2");
    }

    /**
     * Tests the getVoteCounts method.
     */
    @Test
    public void testVoteCounts() {
        // Test getVoteCounts method
        assertEquals(0, IRCandidate.getVoteCount(),"Vote count should be 0");

        IRCandidate.addBallot(ballot);
        assertEquals( 1, IRCandidate.getVoteCount(),"Vote count should be 1");

        IRCandidate.addBallot(ballot);
        assertEquals( 2, IRCandidate.getVoteCount(),"Vote count should be 2");
    }
}