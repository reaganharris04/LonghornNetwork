import java.io.*;
import java.util.*;


/**
 * Utility class responsible for parsing student data from a specified file.
 * It reads student records, validates the attributes, and constructs a list of
 * UniversityStudent objects.
 */
public class DataParser {
/**
     * Reads and parses student information from a given file.
     * Each student's attributes (name, age, major, etc.) are expected to be
     * correctly formatted, typically using a separator (e.g., ':').
     *
     * @param filename The path and name of the input file containing student data (e.g., input_sample.txt).
     * @return A List of UniversityStudent objects created from the parsed file data.
     * @throws IOException If an error occurs during file reading (e.g., file not found).
     * @throws IllegalArgumentException If the data format within the file is incorrect or invalid.
     */
    public static List<UniversityStudent> parseStudents(String filename) throws IOException {
        // need to Implement file reading, line parsing, validation, and object creation.
        return new ArrayList<>();
    }
}
