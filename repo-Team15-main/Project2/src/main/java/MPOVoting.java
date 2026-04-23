import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * The MPOVoting class handles the MPO voting process.
 * It extends the Election class, managing the voting process including reading the voting file,
 * parsing ballots, counting votes, and determining winners.
 * 
 * @author Eric Liu,Yanting Chi
 * @version 1.0
 */
public class MPOVoting extends Election {
	/**
	 * List of all ballots
	 */
    private ArrayList<MPOBallot> allBallots;
    /**
     * Hashmap for all candidates
     */
    private Map<Integer, MPOCandidate> candidates;
    /**
     * Number of seats in the election
     */
    private Integer numSeats = -1;
    /**
     * Number of candidates in the election
     */
    private Integer numCandidates = -1;
    /**
     * Number of ballots in the election
     */
    private Integer numBallots = -1;
    /**
     * List of election winners
     */
    private List<MPOCandidate> winners = new ArrayList<>();
    
    /**
     * Constructs an MPOVoting object.
     *
     * @param electionType the type of election (e.g., "MPO")
     */
    public MPOVoting(String electionType) {
        super(electionType, -1);
        this.allBallots = new ArrayList<MPOBallot>();
        this.candidates = new HashMap<Integer, MPOCandidate>();
    }
    
    /**
     * Calls relevant functionalities to parse the CSV file and 
     * finds the winner of the election.
     *
     * @param votingFileName Name of the file containing voting data.
     */
    @Override
    public void findWinner(String votingFileName) {
    	super.findWinner(votingFileName);
    	parseCSVFile(votingFileName);
        countVotes();
        allocateSeats();
        displayWinners();
    }
    
    /**
     * Allocates the seats among the candidates and determines the winners.
     * Calls tie breaking functionality as required.
     */
    private void allocateSeats() {
    	List<MPOCandidate> sortedCandidates = candidates.values().stream()
    		        .sorted((c1, c2) -> c2.getVoteCount() - c1.getVoteCount())
    		        .collect(Collectors.toList());	       
	    List<MPOCandidate> winnersCandidate = new ArrayList<>();
	    int seatsRemaining = numSeats;
	    int currentVotes = sortedCandidates.get(0).getVoteCount();
	    int num=0;
	    
	    for (MPOCandidate candidate : sortedCandidates) {
	        num++;
	    	// add candidate to substitute winner list if their votes are the same
	        if(candidate.getVoteCount() == currentVotes){
	            winnersCandidate.add(candidate);
	            if (num<sortedCandidates.size())
	            	continue;
	        }
	        
	        if (candidate.getVoteCount() < currentVotes || num==sortedCandidates.size()) {
	            if(winnersCandidate.size()>=seatsRemaining){
	                // if there are more candidates than seats remaining, break the tie
	            	winnersCandidate = breakTie(winnersCandidate, seatsRemaining);
	                winners.addAll(winnersCandidate);
	                break;  
	            }
	            winners.addAll(winnersCandidate);
	            seatsRemaining-=winnersCandidate.size();
	            
	            winnersCandidate.clear();
	            winnersCandidate.add(candidate);
	           
	        }    
	        currentVotes = candidate.getVoteCount();
	    }
    }
    
    /**
     * Breaks a tie between candidates by randomly shuffling the list and selecting a subset.
     * This method is used when there are more tied candidates than available seats.
     *
     * @param tiedCandidates List of candidates who have tied.
     * @param numSeatsNeeded Number of seats to be filled from the tied candidates.
     * @return A list of candidates selected to fill the available seats.
     */
    private List<MPOCandidate> breakTie(List<MPOCandidate> tiedCandidates, int numSeatsNeeded) {
        Collections.shuffle(tiedCandidates); // Shuffle to ensure randomness
        return tiedCandidates.subList(0, numSeatsNeeded); // Select the required number of candidates
    }
    
    /**
     * Parses the CSV file containing voting data for the MPO election.
     * The method reads the file line by line, extracting candidate information and individual votes.
     *
     * @param votingFileName the name of the CSV file to parse
     */
    private void parseCSVFile(String votingFileName) {
    	try {
    		BufferedReader reader = new BufferedReader(new FileReader(votingFileName));
            String line;
            int lineNo = 0;
            int numCandidates = 0;
            ArrayList<String> ballots = new ArrayList();
            
            while ((line = reader.readLine()) != null) {
            	lineNo++;
            	
            	if (lineNo == 2) 
            		this.numSeats = Integer.parseInt(line);
            	
            	if (lineNo == 3) 
            		this.numCandidates = Integer.parseInt(line);
            	
            	if (lineNo == 4)
            		parseCandidateInformation(line);
            	
            	if (lineNo == 5)
            		this.numBallots = Integer.parseInt(line);
            	
            	if (lineNo > 5) {
            		ballots.add(line);
                }
            }
            parseBallots(ballots);
            reader.close();
    	} catch (IOException e) {
		     e.printStackTrace();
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
    	
    	for (String line: ballots) {
	    	 MPOBallot ballot = new MPOBallot(ballotIndex++);
	         String[] votes = line.split(",");
	         for (int i = 0; i < votes.length; i++) {
	             if (votes[i].trim().equals("1")) {
	                 ballot.setCandidateIndex(i);
	                 break;
	             }
	         }
	         allBallots.add(ballot);
    	}
    }
    
    /**
     * Parses candidate information from a line of text.
     * This method extracts and processes information about each candidate, 
     * such as their name and party, and stores it in the candidates map.
     *
     * @param line The line of text containing candidate information.
     */
    private void parseCandidateInformation(String line) {
        List<Integer> startIndices = new ArrayList<>();
        List<Integer> endIndices = new ArrayList<>();

        // Find all indexes of '[' and ']'
        for (int i = 0; i < line.length(); i++) {
            if (line.charAt(i) == '[') {
                startIndices.add(i);
            } else if (line.charAt(i) == ']') {
                endIndices.add(i);
            }
        }

        // Process each candidate's information
        for (int i = 0; i < startIndices.size(); i++) {
            int start = startIndices.get(i) + 1; // +1 to skip '['
            int end = endIndices.get(i);

            // Extracting the candidate information and splitting by ','
            String candidateInfo = line.substring(start, end);
            String[] candidateData = candidateInfo.split(", ");

            String name = candidateData[0].trim();
            String party = candidateData[1].trim();

            candidates.put(i, new MPOCandidate(name, party));
        }
    }
    
    /**
     * Counts the votes for each candidate based on the parsed ballots.
     * This method iterates through all the ballots and increments the vote count
     * for each candidate accordingly.
     */
    private void countVotes() {
        for (MPOBallot ballot : allBallots) {
            int index = ballot.getCandidateVotes();
            this.candidates.get(index).addVotes(1); // Assuming MPOCandidate has an addVote method to increment vote count
        }
    }

    /**
     * Retrieves the total number of ballots cast in the election.
     *
     * @return The total number of ballots.
     */
    public Integer getNumBallots() {
    	return this.numBallots;
    }
    
    /**
     * Retrieves the number of seats available in the election.
     *
     * @return The number of seats.
     */
    public Integer getNumSeats() {
    	return this.numSeats;
    }
    
    /**
     * Retrieves the total number of candidates participating in the election.
     *
     * @return The total number of candidates.
     */
    public Integer getNumCandidates() {
    	return this.numCandidates;
    }
    
    /**
     * Retrieves a copy of all the ballots cast in the election.
     * This method returns a clone of the list of all ballots to ensure encapsulation.
     *
     * @return A clone of the list containing all the ballots.
     */
    public ArrayList<MPOBallot> getAllBallots() {
    	return (ArrayList<MPOBallot>) this.allBallots.clone();
    }
    
    /**
     * Retrieves all the candidates participating in the election.
     * This method returns a map of candidates indexed by their position in the ballot.
     *
     * @return A map of all the candidates.
     */
    public Map<Integer, MPOCandidate> getAllCandidates() {
    	return this.candidates;
    }
    
    /**
     * Retrieves the winner information
     * This method returns a list of all winners
     *
     * @return a list of the winners
     */
    public List<MPOCandidate> getWinners() {
    	return this.winners;
    }
    
    /**
     * Displays the winner information on the screen.
     */
    private void displayWinners() {
    	System.out.println("List of winners:");
    	for (MPOCandidate candidate: winners) {
    		candidate.isWinner = true;
    		double percentage = candidate.getVoteCount() * 1.0 / this.numBallots;
    		percentage *= 100.0;
    		System.out.println(candidate.getCandidateName() + " receievd " + percentage + "percent votes.");
    	}
    	
    	System.out.println("\n\nOther participants information:");
    	for (int i = 0; i < this.numCandidates; i++) {
    		MPOCandidate candidate = this.candidates.get(i);
    		if (candidate.isWinner == false) {
    			double percentage = candidate.getVoteCount() * 1.0 / this.numBallots;
        		percentage *= 100.0;
        		System.out.println(candidate.getCandidateName() + " receievd " + percentage + "percent votes.");
    		}
    	}
    }
}
