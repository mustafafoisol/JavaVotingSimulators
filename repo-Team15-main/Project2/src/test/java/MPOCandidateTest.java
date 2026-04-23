import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for MPOCandidate and methods from inherited Candidate class.
 * 
 * @author Eric liu
 */
class MPOCandidateTest {

    /**
     * Tests the addition and retrieval of votes for MPOCandidate.
     */
    @Test
    void testAddAndGetVotes() {
        MPOCandidate candidate = new MPOCandidate("Bobby Liu", "Party D");

        // Initially, vote count should be 0
        assertEquals(0, candidate.getVoteCount(), "Initial vote count should be 0");

        // Add votes and verify
        candidate.addVotes(5);
        assertEquals(5, candidate.getVoteCount(), "Vote count should be 5 after adding 5 votes");
    }

    /**
     * Tests the candidate's name and party.
     */
    @Test
    void testCandidateDetails() {
        MPOCandidate candidate = new MPOCandidate("Eric Liu", "Party R");

        assertEquals("Eric Liu", candidate.getCandidateName(), "Candidate's name should be Eric Liu");
        assertEquals("Party R", candidate.getCandidatePartyName(), "Candidate's party should be Party R");
    }
}
