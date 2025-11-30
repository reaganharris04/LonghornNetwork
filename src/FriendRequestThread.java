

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

        //log the attempt! 
        System.out.println(Thread.currentThread().getName() + ":" + sender.getName() + " initiated a freidn reuqest to " + receiver.getName()); 
        //lock for dead locks! 
        //two locks for reciever/ sender! lock1 is the lower hashcode! 
        UniversityStudent lock1 = (sender.hashCode() < receiver.hashCode()) ? sender : receiver; 
        UniversityStudent lock2 = (sender.hashCode() < receiver.hashCode()) ? receiver : sender; 

        //locks must be in the correct order!!!
        synchronized (lock1){
            synchronized (lock2){
                //check if friends alredy. Critical Section!
                if(sender.isFriendsWith(receiver)){//make this into a loop to check. 
                    System.out.println(Thread.currentThread().getName() + ": " + sender.getName() + " is already friends with " + receiver.getName()); 
                }else{
                //add mutual friends!!
                    sender.addFriend(receiver); 
                    receiver.addFriend(sender); 
                    System.out.println(Thread.currentThread().getName() + " " + sender.getName() + " and" + receiver.getName() + " are now friends."); 
                }
                //log success
            }
        }
    }
}
