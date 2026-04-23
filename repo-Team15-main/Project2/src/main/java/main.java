import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * main.java is the main file for CSCI 5801 Project 1: Waterfall Implementation and Testing.
 * This is where the user is prompted for the election file, the type of election is determined,
 * and from there the election is processed based on its type.
 *
 * @author Sheikh Amir Mostofa Foisol and Eric Liu.
 * @version 1.0
 */
public class main {
	
	/**
	 * Scanner to take input from user.
	 */
	private static Scanner scanner = new Scanner(System.in);
    
	/**
     * The main method. Calls getInput() and checkArgs() to check user input and run election.
     * Checks if user gives too many arguments or for checkArgs() error.
     * @param args  the command line arguments given by the user.
     * @throws IOException  when getInput() or checkArgs() throws an exception.
     */
    public static void main(String[] args) throws IOException {
        System.out.println("------ELECTION PROCESSING PROGRAM RUNNING------");
        
        String electionType;
        String votingFileName = "5";
        
        votingFileName = takeBallotFileInput(); // "/testing/MPOTest_tie_zero_vote_winner.csv";
        electionType   = decideElectionType(votingFileName);
        String votingFileAbsolutePath = System.getProperty("user.dir") + '/' + votingFileName;
        
        if (electionType == "OPL") {
        	OPLVoting oplVoting = new OPLVoting(electionType, -1);
        	oplVoting.findWinner(votingFileAbsolutePath);
        } else if (electionType == "IR") {
        	IRVoting irVoting = new IRVoting(electionType, -1);
        	irVoting.findWinner(votingFileAbsolutePath);
        } else if (electionType == "MPO") {
        	MPOVoting mpoVoting = new MPOVoting("MPO");
        	mpoVoting.findWinner(votingFileAbsolutePath);
        } else {
        	 System.out.println("------ELECTION is not supported for this type!------");
        }
    }
    
    /**
     * Takes input the name of the voting file from the user.
     * 
     * @return the name of the ballot file.
     */
    public static String takeBallotFileInput() {
    	 boolean isFileValid = false;
    	 String votingFileName = "";
         while (!isFileValid) {
         	
             System.out.println("------Input the CSV file------");
             votingFileName = scanner.nextLine();
             
             isFileValid = isValidInputFile(votingFileName);
             if (!isFileValid) {
             	System.out.println("------Invalid File Name, Input again!------");
             	continue;
             } 
         }
         return votingFileName;
    }
    
    /**
     * Takes input for the number of parties participating in the election.
     * 
     * @return the number of parties taking part in the election.
     */
    public static int takeNumPartiesInput() {
		int numParties = -1;
		System.out.println("------Input number of parties------");
		
		numParties = scanner.nextInt();
		return numParties;
   }
 
    /**
     * Checks the validity for the input file. Checks performed are:
     * 1. The existence of the file.
     * 2. The extension which should be CSV or csv
     * 
     * @param fileName Input file from the system user
     * @return true if the file is valid, false otherwise.
     */
    public static boolean isValidInputFile(String fileName) {
    	String filePath = System.getProperty("user.dir") + '/' + fileName;
        File file = new File(filePath);
        
        System.out.println(filePath);
        System.out.println(fileName.substring(fileName.length()-3)); 
        System.out.println("Working Directory = " + System.getProperty("user.dir"));
        
        try {
	        if(file.exists() && fileName.toUpperCase().endsWith("CSV")) {
	            System.out.println("file exists!");
	            return true;
	        }
	        else {
	            System.out.println("file does not exist!");
	            return false;
	        }
        } catch (Exception e) {
        	e.printStackTrace();
        	return false;
        }
    }
    
    /**
     * This function reads the CSV file provided by the user. Then extracts the election
     * type from the first line and returns the election type.
     * 
     * @param votingFileName the CSV file input by the system user.
     * @return the election type. e.g. "OPL", "IR" etc.
     */
    public static String decideElectionType(String votingFileName) {
    	String filePath = System.getProperty("user.dir") + '/' + votingFileName;;

        try {
            BufferedReader reader = new BufferedReader(new FileReader(filePath));

            String line = reader.readLine(); // Read the first line

            if (line != null) {
                if (line.contains("OPL")) {
                	return "OPL";
                } else if (line.contains("IR")) {
                	return "IR";
                } else if (line.contains("MPO")) {
                	return "MPO";
            	} else {
                	return "UNDEFINED";
                }
            } else {
                System.out.println("The file is empty.");
            }

            reader.close();
        } catch (IOException e) {
            e.printStackTrace();
            return "UNDEFINED";
        }
        
        return "UNDEFINED";
    }
}
