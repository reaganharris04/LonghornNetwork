import java.util.*;


/**
* Represents a student specifically enrolled in a University, extending the base Student class.
 * This class includes functionality for managing roommates, friends, and chat history.
 *
 * Implements calculateConnectionStrength by adding:
 * +4 for roommates,
 * +3 per shared internship,
 * +2 if same major,
 * +1 if same age.
 */
public class UniversityStudent extends Student {
    // TODO: Constructor and additional methods to be implemented
// Additional fields for UniversityStudent (e.g., roommate, friend list, chat history)
    private UniversityStudent roommate;
    private List<UniversityStudent> friends;
    private List<String> chatHistory;
    //do i need to add a lock?? for adding friends and such

    /**
     * Creates a UniversityStudent from raw attributes.
     *
     * @param name student's full name
     * @param age student's age
     * @param gender student's gender
     * @param year student's age
     * @param major student's major
     * @param gpa student's GPA
     * @param roommatePreferences ordered list of roommate ids the student prefers (may be empty)
     * @param previousInternships list of company names the student has interned at (may be empty)
     */
    public UniversityStudent(String name, int age, String gender, int year, String major, double gpa, List<String> roommatePreferences, List<String> previousInternships) { 
      super(name, age, gender, year, major, gpa, roommatePreferences, previousInternships);

      //university specific additions :)
      this.roommate = null;
        this.friends = Collections.synchronizedList(new ArrayList<>()); // Thread-safe list
        this.chatHistory = Collections.synchronizedList(new ArrayList<>()); // Thread-safe list

}







    /**
     * Calculates connection strength using the provided rubric:
     * - +4 if the two students are roommates (this requires a roommate relationship to be known)
     * - +3 for each shared internship company
     * - +2 if both students have the same major
     * - +1 if both students have the same age
     *
     * The method is resilient to null or empty collections.
     *
     * @param other The other student to calculate the connection strength with.
     * @return integer connection strength (>= 0)
     */
    @Override
    public int calculateConnectionStrength(Student other) { 
        // TODO: Implement the connection strength calculation logic.
        int weight = 0;
        if(this.roommate != null && this.roommate.equals(other)){
            weight += 4; 
        }
        int count = 0; 
        //itterate through the interhships array to see if they are the same. 

        for(String intern1 : this.previousInternships){
            //now going through each internship for the main student
            for(String intern2 : other.previousInternships){
                if(intern2.equals(intern1)){
                    count++; 
                    break; 
                }
            }
        }

        weight += (count*3); 
        
        if(this.major.equals(other.major)){
            weight += 2; 
        }
        if(this.age == other.age){
            weight += 1; 
        }

        return weight; 


    }


    //added by me
/**
     * Retrieves the currently assigned roommate.
     * @return The assigned UniversityStudent roommate, or null if unpaired.
     */
    public UniversityStudent getRoommate() {
        return roommate;
    }

    /**
     * Sets the assigned roommate.
     * @param newRoommate The UniversityStudent to be set as the roommate.
     */
    public void setRoommate(UniversityStudent newRoommate) {
        this.roommate = newRoommate;
    }


    /**
     * Adds friend id to this student's friend set in a thread-safe manner.
     * @param friend friend to add
     */
    public synchronized void addFriend(UniversityStudent friend) {
        friends.add(friend); 
    }

        /**
     * checks if they are friends set in a thread-safe manner.
     * @param friend id of friend to add
     * @return true if the students are friends, false otherwise
     */
    public synchronized boolean isFriendsWith(UniversityStudent friend) {
        if(friends.contains(friend)){
            return true; 
        }else{
            return false; 
        }
    }

    /**
     * Appends a message exchanged with a peer to the chat history in a thread-safe manner.
     * @param message text message to add
     */
    public synchronized void addMessage(String message) {
        chatHistory.add(message); 
    }


    /**
     * Returns the student's display name.
     * @return student's name
     */
    @Override
    public String getName(){
        return name; 
    }

    /**
 * Returns a string representation of the UniversityStudent, primarily their name.
 *
 * @return A string containing the student's name and key details.
 */
@Override
public String toString() {

    return this.name; 

}



}

