import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/**
 * The Audit class is responsible for creating and maintaining an audit log file.
 * It provides methods to create the file, write log messages to it, and retrieve its file path.
 * 
 * @author Sheikh Amir Mostofa Foisol , Yanting Chi, Eric Liu
 * @version 1.0
 */
public class Audit {
	/**
	 * The auditFile created with filePath. It stores all the audit logs written by user.
	 */
    private File auditFile;

    /**
     * Constructs an Audit object and initializes any necessary resources.
     */
    public Audit() {
        // Initialize auditFile if needed
    }

    /**
     * Creates an audit file at the specified file path.
     * 
     * @param filePath the path where the audit file should be created
     * 
     */
    public void createAuditFile(String filePath) {
        auditFile = new File(filePath);
        try {
            auditFile.createNewFile();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Writes a log message, prefixed by a timestamp, to the audit file.
     * 
     * @param tag       the tag to prefix the message
     * @param message   the message to write to the audit file
     */
    public void writeLog(String tag, String message) {
        try {
            FileWriter writer = new FileWriter(auditFile, true);
            writer.write(tag + " - " + message + "\n");
            writer.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Returns the absolute file path of the audit file.
     *
     * @return a string representing the absolute file path of the audit file
     */
    public String getFileLocationString() {
        return auditFile.getAbsolutePath();
    }
}
