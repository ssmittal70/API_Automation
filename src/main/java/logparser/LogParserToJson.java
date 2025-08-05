package logparser;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * A simple utility to parse log files and convert each line into a JSON object.
 * The parsed output is saved as a JSON array in a specified output file.
 */
public class LogParserToJson {

    public static void main(String[] args) {
        // Defined input and output file paths
        String inputFilePath = "logs/api-responses.log";
        String outputFilePath = "logs/api-responses.json";

        // Jackson setup for working with JSON
        ObjectMapper mapper = new ObjectMapper();
        ArrayNode logArray = mapper.createArrayNode();

        // Regex pattern to extract log parts: time, thread, level, class, message
        Pattern logPattern = Pattern.compile("^(\\d{2}:\\d{2}:\\d{2}) \\[(\\w+)] (\\w+)\\s+([\\w\\.]+) - (.+)$");

        // Read the log file and parse each line
        try (BufferedReader reader = new BufferedReader(new FileReader(inputFilePath))) {
            String line;

            while ((line = reader.readLine()) != null) {
                ObjectNode logEntry = mapper.createObjectNode();
                Matcher matcher = logPattern.matcher(line);

                if (matcher.matches()) {
                    logEntry.put("timestamp", matcher.group(1));
                    logEntry.put("thread", matcher.group(2));
                    logEntry.put("level", matcher.group(3));
                    logEntry.put("class", matcher.group(4));
                    logEntry.put("message", matcher.group(5));
                } else {
                    // For lines that don't match the expected format (e.g., stack traces)
                    logEntry.put("raw", line);
                }

                logArray.add(logEntry);
            }

        } catch (IOException e) {
            System.err.println("Failed to read the input log file:");
            e.printStackTrace();
            return;
        }

        // Write the parsed JSON array to the output file
        try (FileWriter writer = new FileWriter(outputFilePath)) {
            mapper.writerWithDefaultPrettyPrinter().writeValue(writer, logArray);
            System.out.println("Log parsing complete. JSON saved to: " + outputFilePath);
        } catch (IOException e) {
            System.err.println("Failed to write JSON output:");
            e.printStackTrace();
        }
    }
}
