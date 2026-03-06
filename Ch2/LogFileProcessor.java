import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class LogFileProcessor {
    public static void main(String[] args) {
        String logFilePath = "c:/users/admin/process_log.csv";  // Replace with your actual log file path

        try (BufferedReader br = new BufferedReader(new FileReader(logFilePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                // Assuming CSV format, split line into fields
                String[] fields = line.split(",");
                
                // Process each field as needed
                for (String field : fields) {
                    System.out.print(field + " ");
                }
                System.out.println();  // Move to the next line for the next log entry
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}