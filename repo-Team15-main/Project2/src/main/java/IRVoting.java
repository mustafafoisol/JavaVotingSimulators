/**
 * The IRVoting class implements the logic for an Instant Runoff Voting (IRV) election. 
 * In IRV, voters rank candidates in order of preference. Ballots are initially counted 
 * for each elector's top choice. If a candidate secures more than half of these votes, 
 * they win. Otherwise, the candidate with the fewest votes is eliminated and their 
 * votes are redistributed according to the voters' next preferences. This process is 
 * repeated until a winner is found. Also, some specific situations including ties are 
 * also considered
 * <p>
 * This class extends the generic Election class and overrides its methods to handle 
 * IRV-specific logic such as redistributing ballots and finding the winner.
 *
 * @author Sheikh Amir Mostofa Foisol
 * @version 1.0
 */
import java.io.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.stream.Collectors;
import java.util.stream.Stream;

// TODO: Add all documentations
// TODO: Add all logs!

/**
 * Class representing the Instant-Runoff Voting (IRV) process.
 */
public class IRVoting extends Election {
	/**
	 * Stores number of candidates in the eelection
	 */
	private int currentCandidateCount;
	/**
	 * Number of ballots casted 
	 */
	private int numBallots;
	/**
	 * HashMap to store all candidates against their respective index.
	 */
    private HashMap<Integer, IRCandidate> allCandidates = new HashMap();
    /**
     * List of ballots that needs to be distributed
     */
    private ArrayList<IRBallot> ballotsToRedistribute = new ArrayList<IRBallot>();
    /**
     * List of all ballots casted in the election
     */
    private ArrayList<IRBallot> allBallots = new ArrayList<IRBallot>();

    /**
     * Constructor to initialize IRVoting object.
     *
     * @param electionType Type of the election.
     * @param noOfBallots  Number of ballots in the election.
     */
	public IRVoting(String electionType, int noOfBallots) {
		super(electionType, noOfBallots);
	}


    /**
     * Finds the winner of the election.
     *
     * @param votingFileName Name of the file containing voting data.
     */
    @Override
    public void findWinner(String votingFileName) {
        super.findWinner(votingFileName);
    	createAuditFile();
    	parseCSVFile(votingFileName);
        writeBeginLog();

    	boolean isWinnerFound = false;
        Integer iteration = 1;

    	while (!isWinnerFound) {
    		audit.writeLog("PROCESS", "Distribute ballots iteration: " + iteration);
            redistributeBallot(); // common functionality to distribute ballots

    		boolean isMajority = checkMajority();
    		if (!isMajority) {
    			if (currentCandidateCount == 2) {
                    audit.writeLog("PROCESS", "Down to two candidates...");
    				ArrayList<IRCandidate> candidatePool = new ArrayList();
    				for (Map.Entry<Integer, IRCandidate> e: allCandidates.entrySet()) {
    					if (e.getValue().getIsRunning()) {
    						candidatePool.add(e.getValue());
    					}
    				}
					// tie
					if (candidatePool.get(0).getVoteCount() == candidatePool.get(1).getVoteCount()) {
    					audit.writeLog("PROCESS", "Down to two candidates...Tie!!");
                        int loserIndex = breakTie(2) % 2;
						candidatePool.get(loserIndex).setIsRunning(false);
					} else { // pluraity winner
                        audit.writeLog("PROCESS", "Down to two candidates...Plurality winner!!");
						int loserIndex = 1;
						if (candidatePool.get(0).getVoteCount() < candidatePool.get(1).getVoteCount()) {
							loserIndex = 0;
						}
						candidatePool.get(loserIndex).setIsRunning(false);
					}
					isWinnerFound = true;
    			} else {
    				// have to remove the least vote candidate
                    audit.writeLog("PROCESS", "Removing candidate....");
    				removeCandidate();
    			}
    		} else {
    			isWinnerFound = true;
    		}
            iteration++;
    	}

    	showResults();
        logResults();
    }

    /**
     * Parses the CSV file containing the voting data.
     *
     * @param votingFileName Name of the file containing voting data.
     */
    private void parseCSVFile(String votingFileName) {
    	// the format is fixed, first 4 lines are ballot headers, and the next lines are ballot information
    	/*
    	 * IR
			4
			Rosen (D), Kleinberg (R), Chou (I), Royce (L)
			6
			1,3,4,2
			1,,2,
			1,2,3,
			3,2,1,4
			,,1,2
			,,,1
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

		         if (lineNo == 4)
		        	 this.numBallots = Integer.parseInt(line);

				if (lineNo == 2)
		        	 this.currentCandidateCount = Integer.parseInt(line);

		         if (lineNo > 4)
		        	 ballots.add(line.toString());
		     }

		     parseBallots(ballots);
		     reader.close();
		 } catch (IOException e) {
		     e.printStackTrace();
		 }
	}


    /**
     * Parses the header of the ballot to create IR candidate objects.
     *
     * @param header Header of the ballot.
     */
    @Override
    protected void parseBallotHeader(String header) {
    	String[] candidates = header.split(", ");
    	int currentIndex = 0;
    	for (String candidate: candidates) {
    		String candidateName = candidate.substring(0, candidate.indexOf(' '));
    		String partyName     = candidate.substring(candidate.indexOf('(')+1, candidate.indexOf(')'));
    		IRCandidate ircandidate = new IRCandidate(candidateName, partyName);
    		ircandidate.setIndex(currentIndex);
    		ircandidate.setIsRunning(true);
    		allCandidates.put(currentIndex, ircandidate);
    		currentIndex++;
    	}
    }

    /**
     * Parses the ballots and adds them to the redistribution list.
     *
     * @param ballots List of ballots in string format.
     */
    @Override
    protected void parseBallots(ArrayList<String> ballots) {
    	int ballotIndex = 0;

    	/*
    	 * sample ballot is 2, 3, 1, , => means there are 4 candidates
    	 * first choice is candidate 3
    	 * 2nd choice is candidate   1
    	 * 3rd choice is candidate   2
    	 * no 4th choice. hence this will be stored like below map:
    	 * {3, 1, 2, -1}
    	 */
    	for (String ballot: ballots) {
    		/*StringTokenizer tokenizer = new StringTokenizer(ballot, ",", false);
			int numberOfTokens = tokenizer.countTokens();
			String[] choices = new String[numberOfTokens];
			for (int i = 0; i < numberOfTokens; i++) {
				choices[i] = tokenizer.nextToken();
				//System.err.println(choices[i]);
			}*/
    		List<String> choices = Stream.of(ballot.split(",", -1)).collect(Collectors.toList());
        	ArrayList<Integer> sortedChoices = new ArrayList<>(Collections.nCopies(choices.size(), -1));

        	int index = 0;
        	for (String choice: choices) {
        		index++;
        		if (choice.length() == 0) continue;

        		int choiceNumber = Integer.parseInt(choice);
        		sortedChoices.set(choiceNumber-1, index-1);
        	}

        	IRBallot irballot = new IRBallot(ballotIndex++);
        	irballot.setVotes(sortedChoices);
        	ballotsToRedistribute.add(irballot);
        	allBallots.add(irballot);
    	}
    }

    /**
     * Breaks a tie between candidates.
     *
     * @param candidateIndex Index of the candidate to break tie.
     * @return Index of the candidate that loses the tie.
     */
    protected int breakTie(int candidateIndex) {
        return super.breakTie(candidateIndex);
    }

    /**
     * Redistributes the ballots among the candidates.
     */
    private void redistributeBallot() {
        // Implement the logic to redistribute ballots
    	// for each ballot in ballots to redistribute:
    	//     for each choice  
    	//         if the candidate is selected and running:
    	//              candidate = allCandidates.getKey(candidate index)
    	//              candidate.addBallot(ballot)
        audit.writeLog("PROCESS", "Distributing ballots num: " + ballotsToRedistribute.size());
		for (IRBallot ballot: ballotsToRedistribute) {
			for (Integer choice: ballot.getVotes()) {
				if (choice != -1 && allCandidates.get(choice).getIsRunning()) {
					IRCandidate candidate = allCandidates.get(choice);
					candidate.addBallot(ballot);
                    audit.writeLog("BALLOT", "Ballot index: " + ballot.getIndex() + " assigned to Candidate: " + candidate.getIndex());
					break;
				}
			}
		}
        logBallotStatus();
		ballotsToRedistribute.clear();
    }

    /**
     * Removes a candidate from the election.
     */
    private void removeCandidate() {
        // Implement the logic to remove a candidate

    	// determine least vote candidate
		Integer leastVoteCandidateIndex = getLeastVoteCandidate();
    	// int candidateIndex = getLeastVoteCandidate
    	IRCandidate candidate = allCandidates.get(leastVoteCandidateIndex);
    	candidate.setIsRunning(false);
		currentCandidateCount--;

		for (Ballot ballot: candidate.getBallots()) {
			ballotsToRedistribute.add((IRBallot)ballot);
		}
		candidate.getBallots().clear();
	}

    /**
     * Checks if a candidate has won by majority.
     *
     * @return true if a candidate has majority, otherwise false.
     */
    private boolean checkMajority() {
        // Implement the logic to check if a candidate has a majority of votes
    	// iterate through all the candidates in allCandidates
    	//      record max vote candidate information
    	Integer maxVoteCandidateIdx = -1;
		Integer maxVotes = -1;

		for (Map.Entry<Integer, IRCandidate> cand: allCandidates.entrySet()) {
			if (cand.getValue().getIsRunning() == false)
				continue;

			IRCandidate candidate = cand.getValue();
			if (maxVotes < candidate.getVoteCount()) {
				maxVotes = candidate.getVoteCount();
				maxVoteCandidateIdx = candidate.getIndex();
			}
		}

		if (maxVotes > numBallots/2) {
			for (Map.Entry<Integer, IRCandidate> cand: allCandidates.entrySet()) {
				if (cand.getValue().getIndex() != maxVoteCandidateIdx)
					cand.getValue().setIsRunning(false);
			}
			return true;
		}
    	// if maxVote > numvotes/2:
    	//    for all candidate without the majority vote make isRunning = false 
    	//	  return true
    	// else:
    	//     return false
        return false;
    }

    /**
     * Displays the results of the election.
     */
    private void showResults() {
        // requirement:
        // You should display to the screen the winner(s) and information about the election (e.g. type of election, number of seats).  You do not need to show an audit of the votes but showing the number of ballots cast, the winners and the stats for everyone such as number of votes received is needed.
        System.out.println("Election Type: " + this.getElectionType());
        // System.out.println("Number of Seats: " + numSeats); this is for OPL
        System.out.println("Number of Ballots Cast: " + numBallots);
        System.out.println("Candidates and their vote counts:");
        for (Map.Entry<Integer, IRCandidate> candidateEntry: allCandidates.entrySet()) {
            IRCandidate candidate = candidateEntry.getValue();
            if (candidate.getIsRunning()) {
                System.out.println(candidate.getCandidateName() + ": " + candidate.getVoteCount() + " votes");
            }
        }
        System.out.println("Winner(s):");
        for (Map.Entry<Integer, IRCandidate> candidateEntry: allCandidates.entrySet()) {
            IRCandidate candidate = candidateEntry.getValue();
            if (candidate.getIsRunning()) {
                System.out.println(candidate.getCandidateName());
            }
        }
    }

    /**
     * Gets the index of the candidate with the least votes.
     *
     * @return Index of the candidate with the least votes.
     */
    private Integer getLeastVoteCandidate() {
    	// determine lowest vote
		Integer lowestVoteCount = 200000;
		for (Map.Entry<Integer, IRCandidate> candidateEntry: allCandidates.entrySet()) {
			IRCandidate candidate = candidateEntry.getValue();
			if (candidate.getIsRunning()) {
				lowestVoteCount = Integer.min(lowestVoteCount, candidate.getVoteCount());
			}
		}
    	// check if there is a tie for lowest votes
		ArrayList<IRCandidate> lowVoteCandidates = new ArrayList();
		for (Map.Entry<Integer, IRCandidate> candidateEntry: allCandidates.entrySet()) {
			IRCandidate candidate = candidateEntry.getValue();
			if (candidate.getIsRunning() && lowestVoteCount == candidate.getVoteCount()) {
				lowVoteCandidates.add(candidate);
			}
		} 

		IRCandidate lowestVoteCandidate = lowVoteCandidates.get(0);
		if (lowVoteCandidates.size() > 1) { // tie
            audit.writeLog("PROCESS", "Removing candidates...Tie!!");
			Integer removeIndex = breakTie(lowVoteCandidates.size()) % lowVoteCandidates.size();
			lowestVoteCandidate = lowVoteCandidates.get(removeIndex);

            for (IRCandidate candidate: lowVoteCandidates) {
                audit.writeLog("PROCESS", "tie lowest vote candidate: " + candidate.getIndex());
            }
		}
    	// IF tie:
    	//    add all lowest vote candidates in a arraylist
    	//    choose an index to eliminate with breakTie function
    	//    return the index
    	// else:
    	//	  return the index
    	//
        audit.writeLog("PROCESS", "Removing candidate: " + lowestVoteCandidate.getIndex() + " name " + lowestVoteCandidate.getCandidateName());
    	return lowestVoteCandidate.getIndex();
    }

    /**
     * Getter for all candidates and their index as Hashmap.
     * 
     * @return HashMap for all candidates and their associated index.
     */
    public HashMap<Integer, IRCandidate> getAllCandidates() {
    	return (HashMap<Integer, IRCandidate>) this.allCandidates.clone();
    }
    
    /**
     * Getter for number of ballots casted.
     * 
     * @return number of ballots casted in the election.
     */
    public Integer getNumBallots() {
    	return numBallots;
    }
    
    /**
     * Getter for parsed ballots in the election.
     * 
     * @return the list of ballots after parsing.
     */
    public ArrayList<IRBallot> getBallots() {
    	return (ArrayList<IRBallot>) allBallots.clone();
    }
    
    /**
     * Writes initial voting log to audit file
     */
    private void writeBeginLog() {
		// type of voting, no of candidates, candidates, number of ballots
		audit.writeLog("BEGIN", "Election begins for type " + getElectionType());
		audit.writeLog("BEGIN", "Number of candidates " + currentCandidateCount);
		audit.writeLog("BEGIN", "Candidate information are shown below: ");

		for (Map.Entry<Integer, IRCandidate> entry: allCandidates.entrySet()) {
			IRCandidate candidate = entry.getValue();
            if (candidate.getIsRunning()) {
			    audit.writeLog("BEGIN", "Candidate name: " + candidate.getCandidateName() + " party: " + candidate.getCandidatePartyName() + " index: " + candidate.getIndex());	
            }
        }

		audit.writeLog("BEGIN", "Number of ballot casted: " + numBallots);
	}

    /**
     * Logs which ballot is allocated to which candidate to the audit file
     */
    private void logBallotStatus() {
        // type of voting, no of candidates, candidates, number of ballots
		audit.writeLog("BALLOT", "Candidate ballot allocation now: ");

		for (Map.Entry<Integer, IRCandidate> entry: allCandidates.entrySet()) {
			IRCandidate candidate = entry.getValue();
            if (candidate.getIsRunning()) {
			    audit.writeLog("STATUS", "Candidate name: " + candidate.getCandidateName() + " index: " + candidate.getIndex() + " ballot count: " + candidate.getVoteCount());	
            }
        }
    }

    /**
     * Writes the results in the audit file
     */
    private void logResults() {
        audit.writeLog("RESULT", "Winner(s):");
        for (Map.Entry<Integer, IRCandidate> candidateEntry: allCandidates.entrySet()) {
            IRCandidate candidate = candidateEntry.getValue();
            if (candidate.getIsRunning()) {
                audit.writeLog("RESULT", "Candidate " + candidate.getCandidateName() + " is winner with votecount " + candidate.getVoteCount());
            }
        }
    }
}