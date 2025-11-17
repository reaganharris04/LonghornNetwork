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

    /**
     * Creates a UniversityStudent from raw attributes.
     *
     * @param id unique id for the student
     * @param name student's full name
     * @param age student's age
     * @param gender student's gender
     * @param major student's major
     * @param gpa student's GPA
     * @param roommatePreferences ordered list of roommate ids the student prefers (may be empty)
     * @param previousInternships list of company names the student has interned at (may be empty)
     */
    public UniversityStudent(String id, String name, int age, String gender,
                             String major, double gpa,
                             List<String> roommatePreferences,
                             List<String> previousInternships) { 
      
     //implement consturctor logic to initialize all inherited and new fields                           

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
        return 0; // Placeholder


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
     * @param friendId id of friend to add
     */
    public synchronized void addFriend(String friendId) { ... }

    /**
     * Appends a message exchanged with a peer to the chat history in a thread-safe manner.
     * @param peerId id of the peer
     * @param message text message to add
     */
    public synchronized void addMessage(String peerId, String message) { ... }

    // getters/setters omitted for brevity


}

