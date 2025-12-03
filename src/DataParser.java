import java.io.*;
import java.util.*;


/**
 * Utility class responsible for parsing student data from a specified file.
 * It reads student records, validates the attributes, and constructs a list of
 * UniversityStudent objects.
 */
public class DataParser {

    /**
     * Default constructor for DataParser.
     */
    public DataParser(){
        //constructor. idk what to put in here
    }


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
        List<UniversityStudent> list = new ArrayList<>(); 
        //create empty variables for a general universitystudent. blank of course. have a boolean value that 
        //gets checked if it is made wrong. ony make a student at the end of the while loop if good.
        //no need for a hash map or other functions .
        //String name, int age, String gender, int year, String major, double gpa, List<String> roommatePreferences, List<String> previousInternships
        try(BufferedReader reader = new BufferedReader(new FileReader(filename))){
            String line; 
            Map<String, String> currentStudentData = new HashMap<>();

        while((line = reader.readLine()) != null){ //goes through until the end of the file
        if(line.startsWith("Student:")){
                    // 2. CRITICAL BUG FIX: If we find a new student record...
                    if (!currentStudentData.isEmpty()) {
                        // ...process the *previous* student before starting the new one.
                        list.add(createStudent(currentStudentData));
                        currentStudentData.clear();
                    }
                    continue; // Skip the "Student:" line itself.
                }

                if (line.isEmpty()) {
                    continue; // Skip empty lines
                }
                String[] parts = line.split(":", 2);
                if (parts.length != 2) {
                    //wrong amount of colons
                    throw new IllegalArgumentException("Parsing error: Incorrect format in line: '" + line + "'. Expected format '"); // finish this!!  'Name Simon'. Expected format 'Name: <value>'." + line);
                    
                }

                String key = parts[0].trim();
                String value = parts[1].trim(); 
                
                //store each piece of student data in a hashmap to keep it organized
                currentStudentData.put(key, value);
            }
            if (!currentStudentData.isEmpty()) {
                        // ...process the *previous* student before starting the new one.
                 try {
                    list.add(createStudent(currentStudentData));
                    } catch (Exception e) {
                        //this means there is an error creating the final student! 
                }
            }
            return list; 
        }
    }

    
/**
     * Creates a UniversityStudent object from a map of raw student data attributes.
     * @param currentStudentData A Map containing key-value pairs of student attributes.
     * @return A newly constructed UniversityStudent object.
     * @throws IllegalArgumentException if any required field is missing or invalid.
     */
    public static UniversityStudent createStudent(Map<String, String> currentStudentData){
        List<String> roommatePreferences = new ArrayList<>();
        List<String> previousInternships = new ArrayList<>();

        // 1. Declare all variables to hold parsed student data
        String name = getStringField(currentStudentData, "Name"); 
        String gender = getStringField(currentStudentData, "Gender"); 
        String major = getStringField(currentStudentData, "Major"); 

        int age = getIntField(currentStudentData, "Age");
        int year = getIntField(currentStudentData, "Year");
        double gpa = getDoubleField(currentStudentData, "GPA");

        //now check the lists! 
        String roommateValue = currentStudentData.get("RoommatePreferences"); 
        if(roommateValue != null && !roommateValue.trim().isEmpty()){
            //this means that there are multiple!!!
            String[] roommates = roommateValue.split(","); //doesnt have the ability to go through this with just one roomate or NONE!!
            for(String roommate : roommates){
                String trimmedRoommate = roommate.trim(); 
                if(!trimmedRoommate.isEmpty()){
                    roommatePreferences.add(roommate); 
                }
            }
        }

        String internshipValue = currentStudentData.get("PreviousInternships"); 
        if(internshipValue != null && !internshipValue.trim().isEmpty()){
            //this means that there are multiple!!!
            String[] internships = internshipValue.split(","); //doesnt have the ability to go through this with just one roomate or NONE!!
            for(String internship : internships){
                String trimmedInternship = internship.trim(); 
                if(!trimmedInternship.isEmpty()){
                    previousInternships.add(trimmedInternship); 
                }
            }
        }


        return new UniversityStudent(name, age, gender, year, major, gpa, roommatePreferences, previousInternships); 

    }

    //help function to make sure that we have been given the field..
    private static String getStringField(Map<String, String> data, String key){
        String value = data.get(key); 
        //exception for missing/whitespace
        if (value==null || value.trim().isEmpty()){
            throw new IllegalArgumentException("Missing required student field or empty value: " + key);
        }
        return value.trim(); 
    }

        //help function to make sure that we have been given the field..
    private static int getIntField(Map<String, String> data, String key){
        String value = getStringField(data, key); 
        //exception for missing/whitespace
        try {
            return Integer.parseInt(value); 
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid format for field '" + key + "': Expected integer but got '" + value + "'");
        }
    }

            //help function to make sure that we have been given the field..
    private static double getDoubleField(Map<String, String> data, String key){
        String value = getStringField(data, key); 
        //exception for missing/whitespace
        try {
            return Double.parseDouble(value); 
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Invalid format for field '" + key + "': Expected integer but got '" + value + "'");
        }
    }


}
