import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for IRVoting. It includes the tests for both private and public methods.
 * 
 * @version 1.0
 * @author Sheikh Mostofa Amir Foisol
 */
class IRVotingTest {
	
	/**
	 * Initial IRVoting object used for whole testing
	 */
	private final IRVoting irVoting = new IRVoting("IR", 3);
	/**
	 * Current user directory
	 */
	private final String userDir = System.getProperty("user.dir");
	
	
	/**
	 * This test is intended to test the CSV file parsing. The parsed values would be
	 * the candidate count, the number of ballots, the parties and names extracted from
	 * the header and the ballots are parsed into proper IRBallot objects.
	 * 
	 * The parsing of ballots, party and candidate names are tested separately and hence
	 * only the counts are checked here.
	 */
	@Test
	public void testParseCSVFile() {
		irVoting.findWinner(userDir + "/testing/IR_parse_CSV_test_data.CSV");
		HashMap<Integer, IRCandidate> candidates = irVoting.getAllCandidates();
		
		assertEquals(4, candidates.size());
		assertEquals(4, irVoting.getNumBallots());
	}
	
	/**
	 * Tests the number of ballots formed.
	 * If the ballots are ordered correctly for candidates
	 * 
	 * 1st ballot - 1 4 3 2
	 * 2nd ballot - 1 2 4 3
	 * 3rd ballot - 1 , , ,
	 * 
	 * Precondition: Test file is always IR_parse_CSV_test_data.CSV
	 * Alice get all 4 votes and no redistribution happens
	 */
	@Test
	public void testParseBallots() {
		String fileName = userDir + "/testing/IR_parse_CSV_test_data.CSV";
		irVoting.findWinner(fileName);
		ArrayList<IRBallot> ballots = irVoting.getBallots();
		
		assertEquals(4, ballots.size(), "Number of ballots should be 4!");
		for (IRBallot ballot: ballots) {
			if (ballot.getIndex() == 0) {
				ArrayList<Integer> votes = ballot.getVotes();
				assertEquals(votes.get(0), 0, "1st vote should go to Candidate 0!"); // index is saved at index-1 th place in array
				assertEquals(votes.get(1), 3, "2nd vote should go to Candidate 3!");
				assertEquals(votes.get(2), 2, "3rd vote should go to Candidate 2!");
				assertEquals(votes.get(3), 1, "4th vote should go to Candidate 1!");
			}
			
			if (ballot.getIndex() == 1) {
				ArrayList<Integer> votes = ballot.getVotes();
				assertEquals(votes.get(0), 0, "1st vote should go to Candidate 0!"); // index is saved at index-1 th place in array
				assertEquals(votes.get(1), 1, "2nd vote should go to Candidate 1!");
				assertEquals(votes.get(2), 3, "3rd vote should go to Candidate 3!");
				assertEquals(votes.get(3), 2, "4th vote should go to Candidate 2");
			}

			if (ballot.getIndex() == 2) {
				ArrayList<Integer> votes = ballot.getVotes();
				assertEquals(votes.get(0), 0, "1st vote should go to Candidate 0!"); // index is saved at index-1 th place in array
				assertEquals(votes.get(1), -1, "2nd vote should go to none");
				assertEquals(votes.get(2), -1, "3rd vote should go to none");
				assertEquals(votes.get(3), -1, "4th vote should go to none");
			}
		}
		
	}
	
	/**
	 * Run same election multiple times and check for different winners as there 
	 * is always a tie.
	 * 
	 * Tie between alice and bob.
	 */
	@Test
	public void testBreakTie() {
		Integer AliceWinner = 0;
		for (int i = 0; i < 100; i++) {
			irVoting.findWinner(userDir+"/testing/IR_test_tie_1.CSV");
			HashMap<Integer, IRCandidate> candidates = irVoting.getAllCandidates();
			for (Map.Entry<Integer, IRCandidate> entry: candidates.entrySet()) {
				IRCandidate candidate = entry.getValue();
				if (candidate.getCandidateName().contentEquals("Alice") && candidate.getIsRunning()) {
					++AliceWinner;
				}
			}
		}
		
		assertTrue(AliceWinner <= 55);
	}
	
	/**
	 * Tests the distribution of ballots
	 * Alice and Bob gets equal number of ballots and winner is determined through tie break
	 */
	@Test
	public void testRedistributeBallot() {
		Integer AliceWinner = 0;
		irVoting.findWinner(userDir + "/testing/IR_test_tie_1.CSV");
		HashMap<Integer, IRCandidate> candidates = irVoting.getAllCandidates();
		for (Map.Entry<Integer, IRCandidate> entry: candidates.entrySet()) {
			IRCandidate candidate = entry.getValue();
			if (candidate.getCandidateName().contains("Alice")) {
				assertEquals(2, candidate.getVoteCount());
			}
			else if (candidate.getCandidateName().contains("Bob")) {
				assertEquals(2, candidate.getVoteCount());
			}
			else  {
				assertEquals(0, candidate.getVoteCount());
			}
		}
	}
	
	/**
	 * Tests if candidates are removed if there is a least vote
	 * Case 1: No tie in least vote candidate.
	 * Alice 2, Bob 2 , Charlie 1 vote
	 * Charlie rmeoved and Alice wins with 3 votes
	 */
	@Test
	public void testRemoveCandidate() {
		irVoting.findWinner(userDir + "/testing/IR_remove_candidate_1.CSV");
		HashMap<Integer, IRCandidate> candidates = irVoting.getAllCandidates();
		for (Map.Entry<Integer, IRCandidate> entry: candidates.entrySet()) {
			IRCandidate candidate = entry.getValue();
			if (candidate.getCandidateName().contains("Alice")) {
				assertEquals(3, candidate.getVoteCount());
			}
			if (candidate.getCandidateName().contains("Charlie")) {
				assertEquals(0, candidate.getBallots().size());
			}
		}
	}
	
	/**
	 * Tests if candidates are removed if there is a least vote
	 * Case 2: Tie in least vote candidate.
	 * Alice 2, Bob 2 , Charlie 2 votes
	 * So winner differs each time.
	 */
	@Test
	public void testRemoveCandidateTie() {
		Integer aCount = 0, bCount = 0, cCount = 0;
		for (int i = 0; i < 100; i++) {
			irVoting.findWinner(userDir + "/testing/IR_remove_candidate_2.CSV");
			HashMap<Integer, IRCandidate> candidates = irVoting.getAllCandidates();
			for (Map.Entry<Integer, IRCandidate> entry: candidates.entrySet()) {
				IRCandidate candidate = entry.getValue();
				if (candidate.getCandidateName().contains("Alice") && candidate.getIsRunning()) {
					aCount++;
				}
				if (candidate.getCandidateName().contains("Bob") && candidate.getIsRunning()) {
					bCount++;
				}
				if (candidate.getCandidateName().contains("Charlie") && candidate.getIsRunning()) {
					cCount++;
				}
			}
		}
		
		/**
		 * Using system generated random. So the results vary.
		 */
		assertTrue(aCount <= 50);
		assertTrue(bCount <= 50);
		assertTrue(cCount <= 50);
	}
	
	/**
	 * Tests whether there is a majority winner
	 * If majority occurs, no re-distribution will happen.
	 * Alice 4 votes, Bob 2 votes
	 * Alice winner
	 */
	@Test
	public void checkMajority() {
		irVoting.findWinner(userDir + "/testing/IR_check_majority.CSV");
		HashMap<Integer, IRCandidate> candidates = irVoting.getAllCandidates();
		
		for (Map.Entry<Integer, IRCandidate> entry: candidates.entrySet()) {
			IRCandidate candidate = entry.getValue();
			if (candidate.getCandidateName().contains("Alice")) {
				assertEquals(4, candidate.getVoteCount());
			}
			if (candidate.getCandidateName().contains("Bob")) {
				assertEquals(2, candidate.getVoteCount());
			}
		}
	}
	
	/**
	 * Tests whether getAllCandidates returns a shallow copy
	 */
	@Test
	public void getAllCandidates() {
		irVoting.findWinner(userDir + "/testing/IR_check_majority.CSV");
		HashMap<Integer, IRCandidate> candidates = irVoting.getAllCandidates();
		Integer prevSize = candidates.size();
		candidates.clear();
		candidates = irVoting.getAllCandidates();
		assertTrue(prevSize == candidates.size());
	}
	
	/**
	 * Tests whether getAllBallots returns a shallow copy
	 */
	@Test
	public void getBallots() {
		irVoting.findWinner(userDir + "/testing/IR_check_majority.CSV");
		ArrayList<IRBallot> ballots = irVoting.getBallots();
		Integer prevSize = ballots.size();
		ballots.clear();
		ballots = irVoting.getBallots();
		assertTrue(prevSize == ballots.size());
	}
	
	/**
	 * Tests whether the header for Candidate names and party names are parsed correctly.
	 * Precondition is: The line is correctly formatted
	 */
	@Test
	public void testParseBallotHeader() {
		irVoting.findWinner(userDir + "/testing/IR_parse_CSV_test_data.CSV");
		HashMap<Integer, IRCandidate> candidates = irVoting.getAllCandidates();
		
		for (Map.Entry<Integer, IRCandidate> entry: candidates.entrySet()) {
			IRCandidate candidate = entry.getValue();
			
			if (candidate.getCandidateName().equals("Alice")) {
				assertTrue(candidate.getCandidatePartyName().equals("A Party"));
			}
			if (candidate.getCandidateName().equals("Bob")) {
				assertTrue(candidate.getCandidatePartyName().equals("B Party"));
			}
			if (candidate.getCandidateName().equals("Charlie")) {
				assertTrue(candidate.getCandidatePartyName().equals("C Party"));
			}
			if (candidate.getCandidateName().equals("David")) {
				assertTrue(candidate.getCandidatePartyName().equals("D Party"));
			}
		}
	}
	
//    private IRVoting irVoting;
//    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
//    private final PrintStream originalOut = System.out;
//
//    @BeforeEach
//    void setUp() {
//        irVoting = new IRVoting("IRV", 5);
//        System.setOut(new PrintStream(outContent));
//    }
//
//    @Test
//    void testGenerator() {
//        assertNotNull(irVoting);
//    }
//
//    @Test
//    void testFindWinner() {
//        irVoting.findWinner("test.csv");
//        assertEquals("Candidate 1 wins the election.\n", outContent.toString());
//    }
//
//    @Test
//    void testParseCSVFile() throws IOException {
//        File file = new File("test.csv");
//        assertTrue(file.createNewFile());
//        irVoting.parseCSVFile("test.csv");
//        assertTrue(file.delete());
//    }
//
//    @Test
//    void testParseBallotHeader() {
//        irVoting.parseBallotHeader("Candidate 1,Candidate 2,Candidate 3");
//        assertEquals(3, irVoting.getCurrentCandidateCount());
//    }
//
//    @Test
//    void testParseBallots() {
//        ArrayList<String> ballots = new ArrayList<>();
//        ballots.add("1,2,3");
//        ballots.add("2,1,3");
//        irVoting.parseBallots(ballots);
//        assertEquals(2, irVoting.getNumBallots());
//    }
//
//    @Test
//    void testBreakTie() {
//        irVoting.parseBallotHeader("Candidate 1,Candidate 2,Candidate 3");
//        irVoting.parseBallots(new ArrayList<>());
//        irVoting.getAllCandidates().put(1, new IRCandidate("Candidate 1"));
//        irVoting.getAllCandidates().put(2, new IRCandidate("Candidate 2"));
//        irVoting.getAllCandidates().put(3, new IRCandidate("Candidate 3"));
//        irVoting.getAllCandidates().get(1).setNumVotes(2);
//        irVoting.getAllCandidates().get(2).setNumVotes(2);
//        assertEquals(3, irVoting.breakTie(1));
//    }
//
//    @Test
//    void testRedistributeBallot() {
//        irVoting.parseBallotHeader("Candidate 1,Candidate 2,Candidate 3");
//        ArrayList<String> ballots = new ArrayList<>();
//        ballots.add("1,2,3");
//        ballots.add("2,1,3");
//        irVoting.parseBallots(ballots);
//        irVoting.redistributeBallot();
//        assertEquals(1, irVoting.getAllCandidates().get(1).getNumVotes());
//        assertEquals(1, irVoting.getAllCandidates().get(2).getNumVotes());
//        assertEquals(0, irVoting.getAllCandidates().get(3).getNumVotes());
//    }
//
//    @Test
//    void testRemoveCandidate() {
//        irVoting.parseBallotHeader("Candidate 1,Candidate 2,Candidate 3");
//        irVoting.parseBallots(new ArrayList<>());
//        irVoting.getAllCandidates().put(1, new IRCandidate("Candidate 1"));
//        irVoting.getAllCandidates().put(2, new IRCandidate("Candidate 2"));
//        irVoting.getAllCandidates().put(3, new IRCandidate("Candidate 3"));
//        irVoting.getAllCandidates().get(1).setNumVotes(2);
//        irVoting.getAllCandidates().get(2).setNumVotes(1);
//        irVoting.getAllCandidates().get(3).setNumVotes(0);
//        irVoting.removeCandidate();
//        assertEquals(2, irVoting.getCurrentCandidateCount());
//    }
//
//    @Test
//    void testCheckMajority() {
//        irVoting.parseBallotHeader("Candidate 1,Candidate 2,Candidate 3");
//        irVoting.parseBallots(new ArrayList<>());
//        irVoting.getAllCandidates().put(1, new IRCandidate("Candidate 1"));
//        irVoting.getAllCandidates().put(2, new IRCandidate("Candidate 2"));
//        irVoting.getAllCandidates().put(3, new IRCandidate("Candidate 3"));
//        irVoting.getAllCandidates().get(1).setNumVotes(3);
//        irVoting.getAllCandidates().get(2).setNumVotes(1);
//        irVoting.getAllCandidates().get(3).setNumVotes(1);
//        assertTrue(irVoting.checkMajority());
//    }
//
//    @Test
//    void testShowResults() {
//        irVoting.parseBallotHeader("Candidate 1,Candidate 2,Candidate 3");
//        irVoting.parseBallots(new ArrayList<>());
//        irVoting.getAllCandidates().put(1, new IRCandidate("Candidate 1"));
//        irVoting.getAllCandidates().put(2, new IRCandidate("Candidate 2"));
//        irVoting.getAllCandidates().put(3, new IRCandidate("Candidate 3"));
//        irVoting.getAllCandidates().get(1).setNumVotes(3);
//        irVoting.getAllCandidates().get(2).setNumVotes(1);
//        irVoting.getAllCandidates().get(3).setNumVotes(1);
//        irVoting.showResults();
//        assertEquals("Candidate 1 wins the election.\n", outContent.toString());
//    }
//
//    @Test
//    void testWriteBeginLog() {
//        irVoting.writeBeginLog();
//        assertEquals("IRVoting election started.\n", outContent.toString());
//    }
//
//    @Test
//    void testLogBallotStatus() {
//        irVoting.parseBallotHeader("Candidate 1,Candidate 2,Candidate 3");
//        ArrayList<String> ballots = new ArrayList<>();
//        ballots.add("1,2,3");
//        ballots.add("2,1,3");
//        irVoting.parseBallots(ballots);
//        irVoting.logBallotStatus();
//        assertEquals("Ballot status:\nCandidate 1: 1\nCandidate 2: 1\nCandidate 3: 0\n", outContent.toString());
//    }
//
//    @Test
//    void testLogResults() {
//        irVoting.parseBallotHeader("Candidate 1,Candidate 2,Candidate 3");
//        irVoting.parseBallots(new ArrayList<>());
//        irVoting.getAllCandidates().put(1, new IRCandidate("Candidate 1"));
//        irVoting.getAllCandidates().put(2, new IRCandidate("Candidate 2"));
//        irVoting.getAllCandidates().put(3, new IRCandidate("Candidate 3"));
//        irVoting.getAllCandidates().get(1).setNumVotes(3);
//        irVoting.getAllCandidates().get(2).setNumVotes(1);
//        irVoting.getAllCandidates().get(3).setNumVotes(1);
//        irVoting.logResults();
//        assertEquals("Results:\nCandidate 1: 3\nCandidate 2: 1\nCandidate 3: 1\n", outContent.toString());
//    }
}
