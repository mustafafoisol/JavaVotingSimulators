import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for OPLPartyTest.
 *
 * @author Eric Liu (liu00853)
 */
class OPLPartyTest {

	/**
	 * Private object used for testing.
	 */
    private OPLParty party;
    /**
     * List of candidates in the election.
     */
    private ArrayList<OPLCandidate> candidates;

    /**
     * Function to setup the testing environment before each test case
     */
    @BeforeEach
    void setUp() {
        candidates = new ArrayList<>();
        candidates.add(new OPLCandidate("Eric Liu", "Party A"));
        candidates.add(new OPLCandidate("Bob Liu", "Party A"));
        party = new OPLParty("Party A", candidates);
    }

    /**
     * Tests the addSeats and getAllocatedSeatsCount from the OPLParty class.
     */
    @Test
    void testSeatsAllocation() {
        assertEquals(0, party.getAllocatedSeatsCount(), "Initial allocated seats should be 0");

        party.addSeats(1);
        assertEquals(1, party.getAllocatedSeatsCount(), "Allocated seats should be 1 after adding");

        party.addSeats(2);
        assertEquals(3, party.getAllocatedSeatsCount(), "Allocated seats should be 3 after adding more seats");
    }

    /**
     * Tests the setRemainingVotes and getRemainingVotes from the OPLParty class.
     */
    @Test
    void testRemainingVotes() {
        assertEquals(0, party.getRemainingVotes(), "Initial remaining votes should be 0");

        party.setRemainingVotes(10);
        assertEquals(10, party.getRemainingVotes(), "Remaining votes should be 10 after setting");

        party.setRemainingVotes(20);
        assertEquals(20, party.getRemainingVotes(), "Remaining votes should be 20 after setting");
    }

    /**
     * Tests the getNumCandidates from the OPLParty class.
     */
    @Test
    void testNumCandidates() {
        assertEquals(2, party.getNumCandidates(), "Number of candidates should be 2");
    }

    /**
     * Tests the getCandidates from the OPLParty class.
     */
    @Test
    void testGetCandidates() {
        assertEquals(candidates, party.getCandidates(), "Candidates list should match the provided list");
    }

    /**
     * Test the inherited method getPartyName from the Party class.
     */
    @Test
    void testGetPartyName() {
        assertEquals("Party A", party.getPartyName(), "Party name should be 'Party A'");
    }
}