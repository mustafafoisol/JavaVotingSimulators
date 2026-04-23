import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;

/*
 * OPL
6
Pike (D), Foster (D), Deutsch (R), Borg (R), Jones (R), Smith (I)
3
9
1,,,,,
1,,,,,
,1,,,,
,,,,1,
,,,,,1
,,,1,,
,,,1,,
1,,,,,
,1,,,,
 */

/**
 * Handles the logic for an Open Party List voting system.
 * This class extends the Election class, managing the voting process
 * including grouping candidates, distributing ballots, and allocating seats.
 *
 * @author Sheikh Amir Mostofa Foisol
 * @version 1.0
 */
public class OPLVoting extends Election {
	/**
	 * The number of remaining seats to be allocated after the initial allocation.
	 */
	private int remainingSeatCount;
	/**
	 * The list of parties participating in the election.
	 */
    private ArrayList<Party> parties = new ArrayList();
	/**
	 * The total number of ballots cast in the election.
	 */
    private int numBallots;
	/**
	 * The total number of seats to be allocated in the election.
	 */
    private int numSeats;
	/**
	 * A map associating party names with their respective list of candidates.
	 */
    private HashMap<String, ArrayList<OPLCandidate>> partyCandidateMap = new HashMap();
	/**
	 * The list of ballots cast in the election.
	 */
    private ArrayList<OPLBallot> ballots = new ArrayList();
	/**
	 * A map associating candidate IDs with their respective candidate objects.
	 */
	private HashMap<Integer, OPLCandidate> candidateMap = new HashMap();
	
	/**
	 * Constructs an OPLVoting with a election type and number of ballots.
	 *
	 * @param electionType the type of election
	 * @param noOfBallots  the number of ballots cast in the election
	 */
    public OPLVoting(String electionType, int noOfBallots) {
		super(electionType, noOfBallots);
	}
	
	/**
     * Gets the remaining seat count after initial seat allocation.
     * 
     * @return The number of remaining seats to be allocated.
     */
    public int getRemainingSeatCount() {
        return remainingSeatCount;
    }

    /**
     * Sets the remaining seat count.
     * 
     * @param remainingSeatCount The number of seats remaining after initial allocation.
     */
    public void setRemainingSeatCount(int remainingSeatCount) {
        this.remainingSeatCount = remainingSeatCount;
    }

    /**
     * Gets a list of parties participating in the election.
     * This includes their candidates and the seats allocated to each party.
     * 
     * @return A new ArrayList containing the parties in the election.
     */
    public ArrayList<Party> getParties() {
        return new ArrayList<>(parties);
    }

    /**
     * Gets the total number of ballots cast in the election.
     * 
     * @return The total number of ballots.
     */
    public int getNumBallots() {
        return numBallots;
    }


    /**
     * Gets the total number of seats to be allocated in the election.
     * 
     * @return The total number of seats.
     */
    public int getNumSeats() {
        return numSeats;
    }

    /**
     * Sets the total number of seats to be allocated in the election.
     * 
     * @param numSeats The total number of seats to be set.
     */
    public void setNumSeats(int numSeats) {
        this.numSeats = numSeats;
    }
   
	/**
	 * Groups candidates into their respective parties. This method should be called
	 * before ballots are distributed to ensure that each party contains a list of its
	 * candidates for seat allocation.
	 */
    private void groupCandidates() {
        // Implement the logic to group candidates
		for (Map.Entry<String, ArrayList<OPLCandidate>> entry : partyCandidateMap.entrySet()) {
            String partyName = entry.getKey();
            ArrayList<OPLCandidate> oplCandidates = entry.getValue();
			OPLParty oplParty = new OPLParty(partyName, oplCandidates);
			parties.add(oplParty);
        }
    }

	/**
	 * Distributes ballots to the candidates. Each ballot is examined for the candidate ID
	 * marked as chosen, and the corresponding candidate's vote count is incremented.
	 */
    private void distributeBallots() {
        // Implement the logic to distribute ballots
		audit.writeLog("PROCESS", "Distributing ballots to candidates...");
		for (OPLBallot ballot: ballots) {
			Integer candidateId = ballot.getCandidateId();
			//System.err.println(candidateId);
			OPLCandidate candidate = candidateMap.get(candidateId);
			Integer newVoteCount = candidate.getVoteCount() + 1;
			candidate.setVotes(newVoteCount);
			audit.writeLog("PROCESS", "ballot id: " + ballot.getIndex() + "assigned to candidate index: " + candidate.getCandidateIndex());
		}

    }

	/**
	 * Allocates seats to parties based on the number of votes received. This is the first phase
	 * of seat allocation where each party is allocated a number of seats proportional to its vote count.
	 */
    private void allocateSeats() {
		audit.writeLog("PROCESS", "allocating seats");
        // Implement the logic to allocate seats
		Integer quota = numBallots / numSeats;
		audit.writeLog("PROCESS", "Calculate QUOTA is: " + quota);

		// calculate total votes of parties
		for (Party oplParty: parties) {
			OPLParty party = (OPLParty) oplParty;
			Integer totalVotes = 0;
			for (OPLCandidate candidate: party.getCandidates()) {
				totalVotes += candidate.getVoteCount();
			}

			// one party cant get more seats than its number of candidates
			Integer seatsAllocated = Integer.min(totalVotes/quota, party.getNumCandidates());
			party.addSeats(seatsAllocated);
			remainingSeatCount -= seatsAllocated;
			party.setRemainingVotes(totalVotes - seatsAllocated * quota);
			audit.writeLog("PROCESS", "PartyName: " + party.getPartyName());
			audit.writeLog("PROCESS", "Votes: " + totalVotes + " allocated seats " + seatsAllocated);
		}

		audit.writeLog("PROCESS", "First phase of allcation done. Seats remaining: " + remainingSeatCount);
    }

	/**
	 * Processes the remaining votes after the initial seat allocation. This method continues to allocate
	 * remaining seats to parties with the highest number of leftover votes until all seats are filled.
	 */
    private void processRemainingVotes() {
        // Implement the logic to process remaining votes
		audit.writeLog("PROCESS", "allocating remaining seat no: " + remainingSeatCount);
		audit.writeLog("STATUS", "remaining votes status...");
		
		while (remainingSeatCount > 0) {
			Integer maxRemainingVote = -1;
			for (Party party: parties) {
				OPLParty op = (OPLParty)party;
				if (op.getAllocatedSeatsCount() == op.getNumCandidates()) 
					continue;
				maxRemainingVote = Integer.max(maxRemainingVote, op.getRemainingVotes());
				audit.writeLog("STATUS", op.getPartyName() + " has remaining votes: " + op.getRemainingVotes());
			}
			
			ArrayList<OPLParty> oplParties = new ArrayList<>();
			for (Party party: parties) {
				OPLParty op = (OPLParty)party;
				if (op.getRemainingVotes() == maxRemainingVote)
					oplParties.add(op);
			} 

			// there is a tie
			OPLParty seatWinner = oplParties.get(0); // only one member
			if (oplParties.size() != 1) {
				int winnerIndex = breakTie(oplParties.size()) % oplParties.size();
				seatWinner = oplParties.get(winnerIndex);
			}
			
			audit.writeLog("STATUS", seatWinner.getPartyName() + " has got the seat");
			seatWinner.setRemainingVotes(0);
			seatWinner.addSeats(1);
			remainingSeatCount -= 1;
		}
    }

	/**
	 * Finds the winner of the OPL voting process. This method orchestrates the entire process
	 * of reading the voting file, grouping candidates, distributing ballots, allocating seats,
	 * and processing remaining votes to determine the winners of the election.
	 *
	 * @param votingFileName the name of the file containing voting data
	 */
    @Override
    public void findWinner(String votingFileName) {
        // Implement the logic to find the winner
    	super.findWinner(votingFileName);
    	
		createAuditFile();
		writeBeginLog();

    	parseCSVFile(votingFileName);
    	groupCandidates();
    	distributeBallots();
		allocateSeats();
		while (remainingSeatCount != 0) {
			processRemainingVotes();
		}
		rankCandidates();
		displayWinner();
		logResults();
    }

	/**
	 * Displays the winning parties and the number of seats allocated to each.
	 * This method should be called after all seats have been allocated to present
	 * the final results of the election.
	 */
	private void displayWinner() {
		System.out.println("Election Type: " + this.getElectionType());
        // System.out.println("Number of Seats: " + numSeats); this is for OPL
        System.out.println("Number of Ballots Cast: " + numBallots);
        System.out.println("Winner(s):");
        
		for (Party party: parties) {
			OPLParty oplParty = (OPLParty) party;
			System.out.println("Party name: " + oplParty.getPartyName() + " allocated seats: " + oplParty.getAllocatedSeatsCount());

			if (oplParty.getAllocatedSeatsCount() > 0) {
				System.out.println("Printing winner candidate information...");
				ArrayList<OPLCandidate> candidates = oplParty.getCandidates();
				for (int i = 0; i < oplParty.getAllocatedSeatsCount(); i++) {
					OPLCandidate candidate = candidates.get(candidates.size()-1-i);
					System.out.println("Candidate name: " + candidate.getCandidateName() + " votes: " + candidate.getVoteCount());
				}
			}
		}
	}

	/**
	 * Parses the CSV file containing voting data. The method reads the file line by line,
	 * extracting the necessary information such as the number of seats, number of ballots,
	 * and the ballots themselves.
	 *
	 * @param votingFileName the name of the CSV file to parse
	 */
	private void parseCSVFile(String votingFileName) {
		// the format is fixed, first 5 lines are ballot headers, and the next lines are ballot information
    	/*
    	 * OPL
			6
			Pike (D), Foster (D), Deutsch (R), Borg (R), Jones (R), Smith (I)
			3
			9
			1,,,,,
			1,,,,,
			,1,,,,
			,,,,1,
			,,,,,1
			,,,1,,
			,,,1,,
			1,,,,,
			,1,,,,
    	 */
    	try {
		     BufferedReader reader = new BufferedReader(new FileReader(votingFileName));
		
		     String line;
		     int lineNo = 0;
		     ArrayList<String> ballots = new ArrayList();
		     while ((line = reader.readLine()) != null) {
		         lineNo++;
		         if (lineNo == 3)
		        	 parseBallotHeader(line.toString());
		         if (lineNo == 4) {
		        	 this.numSeats = Integer.parseInt(line);
					 this.remainingSeatCount = numSeats;
				 }
		         if (lineNo == 5)
		        	 this.numBallots = Integer.parseInt(line);
		         
		         if (lineNo > 5)
		        	 ballots.add(line.toString());
		     }
		     
		     parseBallots(ballots);
		     reader.close();
		 } catch (IOException e) {
		     e.printStackTrace();
		 }
	}

	/**
	 * Parses the header of the voting file to initialize candidates. This method extracts
	 * candidate and party information from the header and populates the candidateMap and
	 * partyCandidateMap accordingly.
	 *
	 * @param header the header line from the voting file containing candidate information
	 */
    @Override
    protected void parseBallotHeader(String header) {
    	String[] candidates = header.split(", ");
    	int currentIndex = 0;
    	
    	for (String candidate: candidates) {
    		String candidateName = candidate.substring(0, candidate.indexOf(' '));
    		String partyName     = candidate.substring(candidate.indexOf('(')+1, candidate.indexOf(')'));
    		OPLCandidate oplcandidate = new OPLCandidate(candidateName, partyName);
    		oplcandidate.setCandidateIndex(currentIndex);
			candidateMap.put(currentIndex, oplcandidate);
    		currentIndex++;
    		
    		if (partyCandidateMap.containsKey(partyName) == false) {
    			partyCandidateMap.put(partyName, new ArrayList<OPLCandidate>());
    		} 
    		
    		partyCandidateMap.get(partyName).add(oplcandidate);
    	}
    }

	/**
	 * Parses the list of ballot strings and creates {@code OPLBallot} objects for each one.
	 * Each ballot string represents a voter's choices, with a '1' indicating the selected candidate.
	 * This method reads each ballot, identifies the chosen candidate, and records the vote accordingly.
	 *
	 * @param ballots An {@code ArrayList<String>} representing the list of ballot strings.
	 */
    @Override
    protected void parseBallots(ArrayList<String> ballots) {
    	int ballotIndex = 0;
    	
    	/*
    	 * sample is 1,,,,,,,
    	 * only one index is selected. the particular index is the particular candidate
    	 */
    	for (String ballot: ballots) {
			StringTokenizer tokenizer = new StringTokenizer(ballot, ",", true);
			int numberOfTokens = tokenizer.countTokens();
			String[] choices = new String[numberOfTokens];
			for (int i = 0; i < numberOfTokens; i++) {
				choices[i] = tokenizer.nextToken();
				//System.err.println(choices[i]);
			}

    		OPLBallot oplballot = new OPLBallot(ballotIndex++);
    		for (int i = 0; i < choices.length; i++) {
        		if (choices[i].compareTo("1") == 0) {
        			oplballot.setCandidateId(i);
        			break;
        		}
        	}
        	this.ballots.add(oplballot);
    	}
    }

    /**
     * Writes the starting information log to the audit file.
     */
	private void writeBeginLog() {
		// type of voting, no of candidates, candidates, number of ballots
		audit.writeLog("BEGIN", "Election begins for type " + getElectionType());
		audit.writeLog("BEGIN", "Number of candidates " + candidateMap.size());
		audit.writeLog("BEGIN", "Candidate information are shown below: ");

		for (Map.Entry<Integer, OPLCandidate> entry: candidateMap.entrySet()) {
			OPLCandidate candidate = entry.getValue();
			audit.writeLog("BEGIN", "Candidate name: " + candidate.getCandidateName() + "party: " + candidate.getCandidatePartyName());	
		}

		audit.writeLog("BEGIN", "Number of ballot casted: " + numBallots);
	}

	/**
	 * Ranks candidates according to their votecount inside a party
	 */
	private void rankCandidates() {
		for (Party party: parties) {
			OPLParty oplParty = (OPLParty) party;
			Comparator<OPLCandidate> voteComparator = Comparator.comparingInt(OPLCandidate::getVoteCount);
			Collections.sort(oplParty.getCandidates(), voteComparator);
		}
	}

	/**
	 * Logs the election result to the audit file
	 */
	private void logResults() {
		audit.writeLog("RESULT", "Election Type: " + this.getElectionType());
        // System.out.println("Number of Seats: " + numSeats); this is for OPL
        audit.writeLog("RESULT","Number of Ballots Cast: " + numBallots);
        audit.writeLog("RESULT","Winner(s):");
        
		for (Party party: parties) {
			OPLParty oplParty = (OPLParty) party;
			audit.writeLog("RESULT","Party name: " + oplParty.getPartyName() + " allocated seats: " + oplParty.getAllocatedSeatsCount());

			if (oplParty.getAllocatedSeatsCount() > 0) {
				audit.writeLog("RESULT","Printing winner candidate information...");
				ArrayList<OPLCandidate> candidates = oplParty.getCandidates();
				for (int i = 0; i < oplParty.getAllocatedSeatsCount(); i++) {
					OPLCandidate candidate = candidates.get(candidates.size()-1-i);
					audit.writeLog("RESULT","Candidate name: " + candidate.getCandidateName() + " votes: " + candidate.getVoteCount());
				}
			}
		}
	}
}
