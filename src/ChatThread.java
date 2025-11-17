/**
 * ChatThread simulates an exchange of messages between two students.
 * Messages are appended to each student's chatHistory in a thread-safe manner.
 */
public class ChatThread implements Runnable {
    private UniversityStudent sender;
    private UniversityStudent receiver;
    private String message;



/**
     * Constructs a new ChatThread.
     *
     * @param sender The student sending the message.
     * @param receiver The student receiving the message.
     * @param message The content of the message being sent.
     */
    public ChatThread(UniversityStudent sender, UniversityStudent receiver, String message) {
        // Constructor
        this.sender = sender;
        this.receiver = receiver;
        this.message = message;
    }

/**
     * Executes the thread, simulating the sending of a message and updating
     * the chat history of both students in a thread-safe way.
     */
    @Override
    public void run() {
        // Method signature only
        //Implement the thread-safe logic to append the message to both chat histories.
    }
}
