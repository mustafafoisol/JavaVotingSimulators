import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.*;

/**
 * OPLVotingTest class contains methods for testing the OPLVoting class.
 * This is the System Test for  OPLVoting
 * 
 * @author Eric Liu (liu00853)
 */
class OPLVotingTest {

	/**
	 * Object used for testing.
	 */
	private OPLVoting voting;
	/**
	 * Object used for testing.
	 */
	private final OPLVoting oplVoting = new OPLVoting("OPL", 2);
	/**
	 * Current user directory name
	 */
	private final String userDir = System.getProperty("user.dir");
	/**
	 * filepath for the voting CSV file
	 */
	private String filePath;

	/**
	* Test for the total number of ballots processed and seats allocated post-processing.
	*/
	@Test
	void testTotalBallotsAndSeatsAllocation() {
		voting = new OPLVoting("OPL", 10);
		filePath = userDir + "/testing/OPLTesting.csv";
		voting.findWinner(filePath);

		assertEquals(10, voting.getNumBallots(), "Total number of ballots should be 10 after processing");
		assertEquals(0, voting.getRemainingSeatCount(), "Remaining seats should be 0 after allocation");
		assertEquals(2, voting.getNumSeats(), "Total number of seats should remain 2 after processing");
	}

	/**
	* Test for the allocated seat count for each party.
	*/
	@Test
	void testPartyAllocatedSeats() {
		voting = new OPLVoting("OPL", 10);
		filePath = userDir + "/testing/OPLTesting.csv";
		voting.findWinner(filePath);

		assertEquals(1, ((OPLParty)voting.getParties().get(0)).getAllocatedSeatsCount(), "Party 1 should have 1 seat allocated");
		assertEquals(1, ((OPLParty)voting.getParties().get(1)).getAllocatedSeatsCount(), "Party 2 should have 1 seat allocated");
		assertEquals(0, ((OPLParty)voting.getParties().get(2)).getAllocatedSeatsCount(), "Party 3 should have 0 seats allocated");
	}

	/**
	* Test for the party names for each party in the election.
	*/
	@Test
	void testPartyNames() {
		voting = new OPLVoting("OPL", 10);
		filePath = userDir + "/testing/OPLTesting.csv";
		voting.findWinner(filePath);

		assertEquals("R", voting.getParties().get(0).getPartyName(), "First party should be R");
		assertEquals("D", voting.getParties().get(1).getPartyName(), "Second party should be D");
		assertEquals("I", voting.getParties().get(2).getPartyName(), "Third party should be I");
	}

	/**
	* Test for the candidate names associated with each party.
	*/
	@Test
	void testCandidateAssociationWithParties() {
		voting = new OPLVoting("OPL", 10);
		filePath = userDir + "/testing/OPLTesting.csv";
		voting.findWinner(filePath);

		// Test for party R
		ArrayList<OPLCandidate> candidatesR = ((OPLParty)voting.getParties().get(0)).getCandidates();
		assertEquals("Mostafa", candidatesR.get(0).getCandidateName(), "First candidate of the R party should be Mostafa");
		assertEquals("Chi", candidatesR.get(1).getCandidateName(), "Second candidate of the R party should be Chi");
		// Test for party D
		ArrayList<OPLCandidate> candidatesD = ((OPLParty)voting.getParties().get(1)).getCandidates();
		assertEquals("Joe", candidatesD.get(0).getCandidateName(), "First candidate of the D party should be Joe");
		assertEquals("Eric", candidatesD.get(1).getCandidateName(), "Second candidate of the D party should be Eric");
		// Test for party I
		ArrayList<OPLCandidate> candidatesI = ((OPLParty)voting.getParties().get(2)).getCandidates();
		assertEquals("Bob", candidatesI.get(0).getCandidateName(), "First candidate of the I party should be Bob");
	}

	/**
	* Test for the setters to modify the state of the OPLVoting object and verify the updated state.
	*/
	@Test
	void testSettersAndStateModification() {
		voting = new OPLVoting("OPL", 10);
		voting.setNumSeats(3);
		voting.setRemainingSeatCount(3);
		assertEquals(3, voting.getNumSeats(), "Number of seats should be 3");
		assertEquals(3, voting.getRemainingSeatCount(), "Remaining seats should be 3");
	}
    
	/**
	 * Test setter and getter for remaining seat counts
	 */
	@Test
	public void testSetGetRemainingSeatCount() {
		oplVoting.setRemainingSeatCount(10);
		assertEquals(oplVoting.getRemainingSeatCount(), 10);
	}
	
	/**
	 * Test setter and getter for num seats
	 */
	@Test
	public void testSetGetNumSeats() {
		oplVoting.setNumSeats(10);
		assertEquals(oplVoting.getNumSeats(), 10);
	}
	
	/**
	 * Tests whether the candidates are properly grouped into OPLParties
	 */
	@Test
	public void groupCandidates() {
		String filePath = userDir + "/testing/OPLTest2.csv";
		oplVoting.findWinner(filePath);
		ArrayList<Party> oplParties = oplVoting.getParties();
		
		for (Party party: oplParties) {
			OPLParty oplParty = (OPLParty) party;
			
			ArrayList<String> cNames = new ArrayList();
			for (OPLCandidate oCand: oplParty.getCandidates()) {
				cNames.add(oCand.getCandidateName());
			}
			
			if (oplParty.getPartyName().contentEquals("D")) {
				assertTrue(cNames.contains("Pike"));
				assertTrue(cNames.contains("Foster"));
			}
			
			if (oplParty.getPartyName().contentEquals("R")) {
				assertTrue(cNames.contains("Deutsch"));
				assertTrue(cNames.contains("Borg"));
				assertTrue(cNames.contains("Jones"));
			}
			
			if (oplParty.getPartyName().contentEquals("I")) {
				assertTrue(cNames.contains("Smith"));
			}
		}
	}
	
	/**
	 * Tests the distribution of ballots to candidates
	 */
	@Test
	public void distributeBallots() {
		String filePath = userDir + "/testing/OPLTest2.csv";
		oplVoting.findWinner(filePath);
		ArrayList<Party> oplParties = oplVoting.getParties();
		HashMap<String, Integer> voteMap = new HashMap();
		
		for (Party party: oplParties) {
			OPLParty oplParty = (OPLParty) party;
			
			ArrayList<String> cNames = new ArrayList();
			for (OPLCandidate oCand: oplParty.getCandidates()) {
				voteMap.put(oCand.getCandidateName(), oCand.getVoteCount());
			}
		}
		
		assertEquals(voteMap.get("Pike"), 3);
		assertEquals(voteMap.get("Foster"), 2);
		assertEquals(voteMap.get("Borg"), 2);
		assertEquals(voteMap.get("Jones"), 1);
		assertEquals(voteMap.get("Smith"), 1);
		assertEquals(voteMap.get("Deutsch"), 0);
	}
	
	/**
	 * Test seat allocation based on quota
	 * Case 1: D gets 2 seats, 1 based on quota and 1 based on largest remainder
	 * Case 2: D gets only 1 seat while receiving 6 votes, here no of seats > no of party total candidates
	 */
	@Test
	public void allocateSeats_case1() {
		String filePath = userDir + "/testing/OPLTest2.csv";
		oplVoting.findWinner(filePath);
		
		// Case1
		ArrayList<Party> oplParties = oplVoting.getParties();
		for (Party party: oplParties) {
			OPLParty oplParty = (OPLParty) party;
			
			if (oplParty.getPartyName().contentEquals("D")) {
				assertEquals(2, oplParty.getAllocatedSeatsCount());
			}
		}
	}
	
	
	/**
	 * Test seat allocation based on quota
	 * Case 2: D gets only 1 seat while receiving 6 votes, here no of seats > no of party total candidates
	 */
	@Test
	public void allocateSeats_case2() {		
		// Case2
		String filePath = userDir + "/testing/OPLTesting3.csv";
		oplVoting.findWinner(filePath);
		ArrayList<Party> oplParties = oplVoting.getParties();
		
		for (Party party: oplParties) {
			OPLParty oplParty = (OPLParty) party;
			
			if (oplParty.getPartyName().contentEquals("D")) {
				assertEquals(1, oplParty.getAllocatedSeatsCount());
			}
		}
	}
	
	/**
	 * Tests process remaining votes. 
	 * Only first seat is given based on quota.
	 * Remainder two seats are given to party D and party R as they have most remaining votes
	 */
	@Test
	public void processRemainingVotes() {
		String filePath = userDir + "/testing/OPLTest2.csv";
		oplVoting.findWinner(filePath);
		
		// Case1
		ArrayList<Party> oplParties = oplVoting.getParties();
		for (Party party: oplParties) {
			OPLParty oplParty = (OPLParty) party;
			
			if (oplParty.getPartyName().contentEquals("D")) {
				assertEquals(2, oplParty.getAllocatedSeatsCount());
			}
			
			if (oplParty.getPartyName().contentEquals("R")) {
				assertEquals(1, oplParty.getAllocatedSeatsCount());
			}
		}
	}
	
	/**
	 * Tests whether the CSV file is processed correctly.
	 * The ballot parsing and header for party and candidate name parsing is tested separately 
	 */
	@Test
	public void processCSVFile() {
		String filePath = userDir + "/testing/OPLTest2.csv";
		oplVoting.findWinner(filePath);
		
		assertEquals(3, oplVoting.getNumSeats());
		assertEquals(9, oplVoting.getNumBallots());
	}
	
	
	/**
	 * Tests whether the CSV header is processed correctly
	 */
	@Test
	public void parseHeader() {
		String filePath = userDir + "/testing/OPLTest2.csv";
		oplVoting.findWinner(filePath);
		
		for (Party party: oplVoting.getParties()) {
			OPLParty oplParty = (OPLParty) party;
			
			ArrayList<String> cNames = new ArrayList();
			for (OPLCandidate oCand: oplParty.getCandidates()) {
				cNames.add(oCand.getCandidateName());
			}
			
			if (oplParty.getPartyName().contentEquals("D")) {
				assertTrue(cNames.contains("Pike"));
				assertTrue(cNames.contains("Foster"));
			}
			
			if (oplParty.getPartyName().contentEquals("R")) {
				assertTrue(cNames.contains("Deutsch"));
				assertTrue(cNames.contains("Borg"));
				assertTrue(cNames.contains("Jones"));
			}
			
			if (oplParty.getPartyName().contentEquals("I")) {
				assertTrue(cNames.contains("Smith"));
			}
		}
	}
	
	
	/**
	 * Tests whether the top candidates receives the seats
	 */
	public void rankCandidates() {
		String filePath = userDir + "/testing/OPLTest2.csv";
		oplVoting.findWinner(filePath);
		
		for (Party party: oplVoting.getParties()) {
			OPLParty oplParty = (OPLParty) party;
			
			// From party D Pike:3 Foster:2 votes
			if (oplParty.getPartyName().contentEquals("D")) {
				assertEquals(oplParty.getCandidates().get(0), "Pike");
				assertEquals(oplParty.getCandidates().get(1),"Foster");
			}
			
			// From party R Borg: 2 votes
			if (oplParty.getPartyName().contentEquals("R")) {
				assertEquals(oplParty.getCandidates().get(0), "Borg");
			}
		}
	}
}
