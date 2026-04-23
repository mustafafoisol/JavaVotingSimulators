import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for MPOBallot and the inherited getIndex() from Ballot class.
 * 
 * @author Eric Liu
 */
class MPOBallotTest {

    /**
     * Tests the setting and getting of the candidate index in MPOBallot.
     */
    @Test
    void testSetAndGetCandidateIndex() {
        MPOBallot mpoBallot = new MPOBallot(1);

        // Initially, candidateIndex should be -1
        assertEquals(-1, mpoBallot.getCandidateVotes(), "Initial candidate index should be -1");

        // Set candidate index and verify
        mpoBallot.setCandidateIndex(2);
        assertEquals(2, mpoBallot.getCandidateVotes(), "Candidate index should be 2 after setting");

        // Set candidate index to a different value and verify
        mpoBallot.setCandidateIndex(5);
        assertEquals(5, mpoBallot.getCandidateVotes(), "Candidate index should be 5 after setting");
    }

    /**
     * Tests the ballot index inherited from Ballot class.
     */
    @Test
    void testGetBallotIndex() {
        MPOBallot mpoBallot1 = new MPOBallot(0);
        MPOBallot mpoBallot2 = new MPOBallot(999);

        assertEquals(0, mpoBallot1.getIndex(), "Ballot index should be 0 for mpoBallot1");
        assertEquals(999, mpoBallot2.getIndex(), "Ballot index should be 999 for mpoBallot2");
    }
}
