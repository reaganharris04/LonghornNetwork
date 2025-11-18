import java.io.*;
import java.util.*;


/**
 * Utility class responsible for parsing student data from a specified file.
 * It reads student records, validates the attributes, and constructs a list of
 * UniversityStudent objects.
 */
public class DataParser {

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
            return list; 
        }
    }

    public static UniversityStudent createStudent(Map<String, String> currentStudentData){
            String name = currentStudentData.get("Name");
            int age = Integer.parseInt(currentStudentData.get("Age"));
            String gender = currentStudentData.get("Gender"); 
            int year = Integer.parseInt(currentStudentData.get("Year"));
            String major = currentStudentData.get("Major"); 
            double gpa = Double.parseDouble(currentStudentData.get("GPA"));
            List<String> roommatePreferences = new ArrayList<>(); 

            String[] roomates = currentStudentData.get("RoomatePreferences").split(","); //doesnt have the ability to go through this with just one roomate or NONE!!
            for(int i = 0; i < roomates.length; i++){
                roommatePreferences.add(roomates[i]); 
            }
            List<String> previousInternships = new ArrayList<>(); 
            String[] internships = currentStudentData.get("PreviousInternships").split(",");
            for(int i = 0; i < roomates.length; i++){
                previousInternships.add(internships[i]); 
            }

             return new UniversityStudent(name, age, gender, year, major, gpa, roommatePreferences, previousInternships); 

    }



}
