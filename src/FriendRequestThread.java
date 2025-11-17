

/**
 * FriendRequestThread simulates sending a friend request from one user to another.
 * Updates the friends list in a thread-safe way and logs the event.
 */
public class FriendRequestThread implements Runnable {
    private UniversityStudent sender;
    private UniversityStudent receiver;


/**
     * Constructs a new FriendRequestThread.
     *
     * @param sender The student initiating the friend request.
     * @param receiver The student receiving the friend request.
     */
    public FriendRequestThread(UniversityStudent sender, UniversityStudent receiver) {
        // Constructor
        this.sender = sender;
        this.receiver = receiver;
    }

        /**
     * Executes the friend request: check current state, update both students' friend sets,
     * and log actions. Use synchronized blocks or concurrent collections as needed.
     */
    @Override
    public void run() {
        // Method signature only
        // TODO: Implement the thread-safe logic to add each student to the other's friend list.
    }
}
