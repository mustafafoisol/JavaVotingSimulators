import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.Arrays;
/**
 * Test class for IRBallot.
 *
 * @author Yanting Chi (chi00068)
 */
//junit.jupiter.testinstance.lifecycle.default = per_class;
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class IRBallotTest {

	/**
	 * Object to test the ballot
	 */
    private IRBallot IRBallot;
    /**
     * Initial index for ballot
     */
    private final int ballotIndex = 1;
    /**
     * Initial votes as array list
     */
    private final ArrayList<Integer>  votes = new ArrayList<Integer>(Arrays.asList(1,2,3,4,5));

    /**
     * Sets up the test environment before each test.
     */
    
    /**
     * Initial setup method for all the test cases.
     */
    @BeforeAll
    public void setUp() {
        IRBallot = new IRBallot(ballotIndex);
    }


    /**
     * Tests the setVotes method of the IRBallot class.
     */
    @Test
    public void testSetVotes() {
        IRBallot.setVotes(votes);
        assertEquals(votes, IRBallot.getVotes(),"vote number should be set correctly");
    }


    /**
     * Tests the getVotes method of the IRBallot class.
     */
    @Test
    public void testGetVotes() {
        IRBallot.setVotes(votes);
        System.out.println(votes);
        assertEquals(votes, IRBallot.getVotes(),"vote number should be get correctly");
    }
}
