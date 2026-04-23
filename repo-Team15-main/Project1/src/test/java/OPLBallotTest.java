import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for OPLBallot.
 *
 * @author Eric Liu (liu00853)
 */
class OPLBallotTest {

	/**
     * Tests the getters and setters from the OPLBallot.
     */
    @Test
    void testCandidateId() {
        OPLBallot oplBallot = new OPLBallot(1);

        assertEquals(-1, oplBallot.getCandidateId(), "Initial candidate ID should be -1");

        oplBallot.setCandidateId(1);
        assertEquals(1, oplBallot.getCandidateId(), "Candidate ID should be 1 after setting");

        oplBallot.setCandidateId(3);
        assertEquals(3, oplBallot.getCandidateId(), "Candidate ID should be 3 after setting");
    }

    /**
     * Tests the inherited getIndex() method from the Ballot class in OPLBallot.
     */
    @Test
    void testGetIndex() {
        OPLBallot oplBallot1 = new OPLBallot(0);
        OPLBallot oplBallot2 = new OPLBallot(999);

        assertEquals(0, oplBallot1.getIndex(), "Index should be 0 for oplBallot1");
        assertEquals(999, oplBallot2.getIndex(), "Index should be 999 for oplBallot2");
    }
}
