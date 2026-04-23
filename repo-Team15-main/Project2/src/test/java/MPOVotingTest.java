import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Test class for MPOVOting.
 *
 * @author Sheikh Mostofa Amir Foisol, Yanting Chi
 */
class MPOVotingTest {
	
	/**
	 * Current user directory name;
	 */
	private final String userDir = System.getProperty("user.dir");
	
	/**
	 * Tests whether election information is parsed properly from the ballot file.
	 * It tests the candidate information parsing, number of ballots, number of seats,
	 * number of candidates properties. Parsing of ballots is done as a separate test.
	 */
	@Test
	void testElectionInformation() {
		MPOVoting mv = new MPOVoting("MPO");
		String votingFileName = userDir + "/testing/MPOTest1.csv";
		mv.findWinner(votingFileName);
		
		Integer numSeats = mv.getNumSeats();
		Integer numCandidates = mv.getNumCandidates();
		Integer numBallots = mv.getNumBallots();
		
		assertEquals(2, numSeats);
		assertEquals(6, numCandidates);
		assertEquals(9, numBallots);
		
		Map<Integer, MPOCandidate> candidates = mv.getAllCandidates();
		
		// [Pike, D], [Foster, D], [Deutsch, R], [Borg, R], [Jones, R], [Smith, I]
		assertEquals(candidates.get(0).getCandidateName(), "Pike");
		assertEquals(candidates.get(0).getCandidatePartyName(), "D");
		
		assertEquals(candidates.get(1).getCandidateName(), "Foster");
		assertEquals(candidates.get(1).getCandidatePartyName(), "D");
	
		assertEquals(candidates.get(2).getCandidateName(), "Deutsch");
		assertEquals(candidates.get(2).getCandidatePartyName(), "R");
	
		assertEquals(candidates.get(3).getCandidateName(), "Borg");
		assertEquals(candidates.get(3).getCandidatePartyName(), "R");
	
		assertEquals(candidates.get(4).getCandidateName(), "Jones");
		assertEquals(candidates.get(4).getCandidatePartyName(), "R");
	
		assertEquals(candidates.get(5).getCandidateName(), "Smith");
		assertEquals(candidates.get(5).getCandidatePartyName(), "I");
	}

    /**
	 * Tests whether a single election winner is correctly found
	 */
    @Test
	void testSingleWinner() {
		MPOVoting mv = new MPOVoting("MPO");
		String votingFileName = userDir + "/testing/MPOTest_single_winner.csv";
		mv.findWinner(votingFileName);

        // checkWinner
        List<MPOCandidate> winner=mv.getWinners();
        assertEquals(winner.get(0).getCandidateName(),"Pike");
	}
    
    /**
 	 * Tests whether a single election winner when there is a tie
 	 */
    @Test
 	void testSingleWinnerTie() {
     	Integer pikeWins = 0, fosterWins = 0;
     	for (int i = 0; i < 20; i++) {
     		MPOVoting mv = new MPOVoting("MPO");
     		String votingFileName = userDir + "/testing/MPOTest_single_winner_tie.csv";
     		mv.findWinner(votingFileName);
            List<MPOCandidate> winner=mv.getWinners();
            if (winner.get(0).getCandidateName().contains("Pike")) {
            	pikeWins++;
            } else {
            	fosterWins++;
            }
     	}
     	
     	assertTrue(pikeWins < 14);
     	assertTrue(fosterWins < 14);
 	}
    
    /**
	 * Tests whether election winner is correctly found when there is a tie and there are multiple
	 * winners. Here foster and borg are 2nd winners by turns as a result of tie breaking.
	 */
    @Test
	void testTieAndMultipleWinner() {
    	Integer fCount = 0, bCount = 0;
    	
    	for (int i = 0; i < 10; i++) {
    		MPOVoting mv = new MPOVoting("MPO");
    		String votingFileName = userDir + "/testing/MPOTest1.csv";
    		mv.findWinner(votingFileName);
            List<MPOCandidate> winners = mv.getWinners();
            if (winners.get(1).getCandidateName().contains("Foster")) {
            	fCount++;
            } else 
            	bCount++;
    	}
    	
    	assertTrue(fCount < 8);
    	assertTrue(bCount < 8);
	}
	
    /**
     * Tests the parsing of MPO ballots from the 'MPOTest1.csv' file.
     */
    @Test
    void testParseBallots() {
        MPOVoting mpoVoting = new MPOVoting("MPO");
        String votingFileName = userDir + "/testing/MPOTest1.csv";
        mpoVoting.findWinner(votingFileName);

        ArrayList<MPOBallot> ballots = mpoVoting.getAllBallots();
        assertEquals(9, ballots.size(), "There should be 9 ballots parsed");

        assertEquals(0, ballots.get(0).getCandidateVotes(), "First ballot should vote for candidate at index 0");
        assertEquals(0, ballots.get(1).getCandidateVotes(), "Second ballot should vote for candidate at index 0");
        assertEquals(1, ballots.get(2).getCandidateVotes(), "Third ballot should vote for candidate at index 1");
        assertEquals(4, ballots.get(3).getCandidateVotes(), "Fourth ballot should vote for candidate at index 4");
        assertEquals(5, ballots.get(4).getCandidateVotes(), "Fifth ballot should vote for candidate at index 5");
        assertEquals(3, ballots.get(5).getCandidateVotes(), "Sixth ballot should vote for candidate at index 3");
        assertEquals(3, ballots.get(6).getCandidateVotes(), "Seventh ballot should vote for candidate at index 3");
        assertEquals(0, ballots.get(7).getCandidateVotes(), "Eighth ballot should vote for candidate at index 0");
        assertEquals(1, ballots.get(8).getCandidateVotes(), "Ninth ballot should vote for candidate at index 1");
    }
    
    /**
     * Tests the scenario when candidates have zero votes. In this case there are 4 seats, 
     * 6 candidates. 3 candidates are declared winners as they received votes. 4th winner 
     * is one of the candidates receiving 0 vote by tie break.
     */
    @Test
    void testWinnerWithZeroVotes() {
    	 MPOVoting mpoVoting = new MPOVoting("MPO");
         String votingFileName = userDir + "/testing/MPOTest_tie_zero_vote_winner.csv";
         
         mpoVoting.findWinner(votingFileName);
         ArrayList<MPOCandidate> winners = (ArrayList<MPOCandidate>) mpoVoting.getWinners();
         
         for (MPOCandidate cd: winners) {
        	 System.out.println(cd.getCandidateName() + " - " + cd.getVoteCount());
         }
         // there should be 4 winners
         assertEquals(4, winners.size());
         
         // check 4th winner has 0 votes. tie breaking is checked in another test case
         assertEquals(0, winners.get(3).getVoteCount());
    }
    
    /**
     * Test to check if ballots are properly distributed among candidates.
     */
    @Test
    void testCountVotes() {
		MPOVoting mv = new MPOVoting("MPO");
		String votingFileName = userDir + "/testing/MPOTest1.csv";
		mv.findWinner(votingFileName);
		
		Integer numSeats = mv.getNumSeats();
		Integer numCandidates = mv.getNumCandidates();
		Integer numBallots = mv.getNumBallots();
		
		assertEquals(2, numSeats);
		assertEquals(6, numCandidates);
		assertEquals(9, numBallots);
		
		Map<Integer, MPOCandidate> candidates = mv.getAllCandidates();
		
		// [Pike, D], [Foster, D], [Deutsch, R], [Borg, R], [Jones, R], [Smith, I]
		assertEquals(candidates.get(0).getVoteCount(), 3);
		assertEquals(candidates.get(1).getVoteCount(), 2);
		assertEquals(candidates.get(2).getVoteCount(), 0);
		assertEquals(candidates.get(3).getVoteCount(), 2);
		assertEquals(candidates.get(4).getVoteCount(), 1);
		assertEquals(candidates.get(5).getVoteCount(), 1);
    }
}
