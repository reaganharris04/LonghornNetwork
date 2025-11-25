import java.util.*;

/**
 * GaleShapley implements the stable matching algorithm tailored to roommate assignment.
 *
 * Behavior:
 * - Each student proposes down their preference list until matched or exhausted.
 * - Students without preferences remain unpaired.
 * - Matching is mutual only when both parties prioritize each other (algorithm guarantees stability).
 */
public class GaleShapley {
    //map for who each student is currently matched with
    //which preerred student is the next one a student will propose to? a map pointer
    //queue for unpaired students
    //ranking map for current partner vs new proposer
/**
     * Executes the Gale-Shapley algorithm to find a stable pairing of roommates
     * among the given list of students. Students with preferences will attempt to propose.
     *
     * @param students The list of UniversityStudent objects to be matched.
     */
    public static void assignRoommates(List<UniversityStudent> students) {
        //implements the GaleShipley logic
        //first initialize the core data studctures
        //second create the pre-processing with ranking map and initialize proposal pointers
        //third i need to do the algorithm loop
        //this runs as long as students free to propose
        //fourth i need to finalize the matches

        for(UniversityStudent student : students){
            //iterate through each student! 
            if(student.roommatePreferences.isEmpty()){
                //skip, doesnt care about who they are with!
                break; 
            }
            //go through the prefererred roomates. if any match then they are prioritized in thr queue! 
            //A proposal is accepted if the receiver is unpaired or prefers the proposer over their current roommate.

        }
        
    }
}
