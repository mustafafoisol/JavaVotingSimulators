import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;

import static org.junit.jupiter.api.Assertions.*;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

/**
 * Test class for Audit.
 *
 * @author Sheikh Mostofa Amir Foisol )foiso001)
 */
//junit.jupiter.testinstance.lifecycle.default = per_class;
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class AuditTest {
	
	/**
	 * Private testing object to test audit.
	 */
	private final Audit audit = new Audit();
	/**
	 * Test fileName for audit
	 */
	private final String auditFileName = "audit.txt";
	
	/**
	 * Tests whether a file is created with correct name.
	 */
	@Test
	public void createAuditFile() {
		audit.createAuditFile(auditFileName);
		String fileLocation = audit.getFileLocationString();
		assertTrue(fileLocation.contains(auditFileName));
	}
	
	
	/**
	 * Tests whether log is written properly in the audit file.
	 */
	@Test
	public void writeLog() {
		audit.createAuditFile(auditFileName);
		String TAG = "TEST";
		String message = "testing audit file";
		audit.writeLog(TAG, message);
		String fileLocation = audit.getFileLocationString();
		
		try (BufferedReader br = new BufferedReader(new FileReader(fileLocation))) {
	        String firstLine = br.readLine();
	        assertTrue(firstLine.contains(TAG));
	        assertTrue(firstLine.contains(message));
	    } catch (IOException e) {
	        e.printStackTrace();
	    }
	}
	
	/**
	 * Tests whether the file location contains the fileName
	 */
	@Test
	public void getFileLocationString() {
		String fileLocationString = audit.getFileLocationString();
		assertTrue(fileLocationString.contains(auditFileName));
	}
	
	/**
	 * Cleanup created files if exists
	 */
	@AfterAll
	public void deleteFile() {
		String filePath = audit.getFileLocationString();
		
		try {
			Files.delete(Paths.get(filePath));
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
}
