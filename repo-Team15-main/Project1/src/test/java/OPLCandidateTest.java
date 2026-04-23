import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for OPLCandidate.
 *
 * @author Eric Liu (liu00853)
 */
class OPLCandidateTest {

    /**
     * Tests the setVotes and getVoteCount from the OPLCandidate class.
     */
    @Test
    void testVotes() {
        OPLCandidate candidate = new OPLCandidate("Eric Liu", "Party A");

        assertEquals(0, candidate.getVoteCount(), "Initial vote count should be 0");

        candidate.setVotes(100);
        assertEquals(100, candidate.getVoteCount(), "Vote count should be 100 after setting");

        candidate.setVotes(200);
        assertEquals(200, candidate.getVoteCount(), "Vote count should be 200 after setting");
    }

    /**
     * Tests the setPartyRank and getPartyRank from the OPLCandidate class.
     */
    @Test
    void testPartyRank() {
        OPLCandidate candidate = new OPLCandidate("Bob Liu", "Party B");

        candidate.setPartyRank(1);
        assertEquals(1, candidate.getPartyRank(), "Party rank should be 1 after setting");

        candidate.setPartyRank(2);
        assertEquals(2, candidate.getPartyRank(), "Party rank should be 2 after setting");
    }

    /**
     * Test the setCandidateIndex and getCandidateIndex from the OPLCandidate class.
     */
    @Test
    void testCandidateIndex() {
        OPLCandidate candidate = new OPLCandidate("Joe Liu", "Party C");

        // Test setting and getting candidate index
        candidate.setCandidateIndex(10);
        assertEquals(10, candidate.getCandidateIndex(), "Candidate index should be 10 after setting");

        candidate.setCandidateIndex(100);
        assertEquals(100, candidate.getCandidateIndex(), "Candidate index should be 100 after setting");
    }

    /**
     * Tests the inherited methods getCandidateName and getCandidatePartyName from the Candidate class.
     */
    @Test
    void testInheritedMethods() {
        OPLCandidate candidate = new OPLCandidate("Bob Liu", "Party D");

        assertEquals("Bob Liu", candidate.getCandidateName(), "Candidate name should be 'Bob Liu'");
        assertEquals("Party D", candidate.getCandidatePartyName(), "Candidate party name should be 'Party D'");
    }
}
