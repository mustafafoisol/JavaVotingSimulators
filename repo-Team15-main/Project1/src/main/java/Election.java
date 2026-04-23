import java.text.SimpleDateFormat;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.Date;
import java.util.Random;

/**
 * The Election class represents an election process, including the type of election, 
 * number of parties participating, and methods to parse ballots, find the winner, 
 * and create an audit file.
 * 
 * The class contains methods that can be implemented for specific election types 
 * and also includes a method to break ties using a random number generator.
 *
 * @author Sheikh Amir Mostofa Foisol
 * @version 1.0
 */
public class Election {
	/**
	 * Type of the election.
	 */
	private String electionType;
	/**
	 * Number of parties in the election.
	 */
    private int numParties;
    /**
     * The audit class to write logs
     */
    protected Audit audit;
    /**
     * Seed for the random function
     */
    private long seed = System.currentTimeMillis();

    /**
     * Constructs an Election object with the specified election type and number of parties.
     *
     * @param electionType the type of election (e.g., "IR", "OPL", etc.)
     * @param numParties   the number of parties participating in the election
     */
    public Election(String electionType, int numParties) {
        this.electionType = electionType;
        this.numParties = numParties;
        this.audit = new Audit();
    }

    /**
     * Finds the winner of the election based on the voting data provided in a file.
     *
     * @param votingFilename the name of the file containing the voting data
     */
    public void findWinner(String votingFilename) {
        // Implement the logic to find the winner
    }

    /**
     * Parses the header of a ballot to extract relevant information.
     *
     * @param header a string representing the header of a ballot
     */
    protected void parseBallotHeader(String header) {
        // Implement the logic to parse the ballot header
    }

    /**
     * Parses a list of ballots to extract voting data.
     *
     * @param ballots an ArrayList of strings representing individual ballots
     */
    protected void parseBallots(ArrayList<String> ballots) {
        // Implement the logic to parse the ballots
    }

    /**
     * Creates an audit file containing details of the election process.
     */
    protected void createAuditFile() {
        Date date = new Date();
        SimpleDateFormat formatter = new SimpleDateFormat("MM-dd-yyyy");
        String dateString = formatter.format(date);
        LocalTime localTime = LocalTime.now();
        audit.createAuditFile("audit-"+electionType+"-"+dateString+"-"+localTime.getHour()+"-"+localTime.getMinute()+".txt");
    }
    
    /**
     * Breaks a tie between candidates by randomly selecting a winner.
     *
     * @param n an integer representing the number of candidates in the tie
     * @return an integer representing the index of the winning candidate
     */
    protected int breakTie(int n) {
    	Random random = new Random();
    	random.setSeed(System.currentTimeMillis());
    	int winner = Math.abs(random.nextInt(0, n));
    	return winner;
    }
    
    /**
     * Getter for election type.
     * 
     * @return the type of election e.g. "OPL"
     */
    public String getElectionType() {
        return electionType;
    }

    /**
     * Getter for number of parties in the election.
     * 
     * @return number of parties participating in the election.
     */
    public Integer getNumParties() {
        return numParties;
    }
}