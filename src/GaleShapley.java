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
    //which preerred student is the next one a student will propose to? a map pointer
    //queue for unpaired students
    //ranking map for current partner vs new proposer
    /**
     * Default constructor for GaleShipley
     */
    private GaleShapley() { }



/**
     * Executes the Gale-Shapley algorithm to find a stable pairing of roommates
     * among the given list of students. Students with preferences will attempt to propose.
     *
     * @param students The list of UniversityStudent objects to be matched.
     */
    public static void assignRoommates(List<UniversityStudent> students) {
        Map<String, UniversityStudent> studentMap = new HashMap<>(); //names to university student 
        Map<UniversityStudent, Integer> pointer = new HashMap<>(); //this keeps track of the index of the preferences for their proposal! 
        Queue<UniversityStudent> unpairedQueue = new LinkedList<>(); //these people have no pairs!

            //first initialize the core data studctures
            for(UniversityStudent student : students){
                //goes through each student to initialize structure 
                student.setRoommate(null); 
                studentMap.put(student.name, student); 
                if(!student.roommatePreferences.isEmpty() && student.roommatePreferences != null){
                    //these have a preference!!!
                    unpairedQueue.add(student); 
                    pointer.put(student, 0); //we want to start proposing at the 0th index. 
                }
            }

            while (!unpairedQueue.isEmpty()) {
                //loop until all of the people have proposed! 
                UniversityStudent proposer = unpairedQueue.poll(); //gets the top person in the queue!
                if(proposer.roommatePreferences.isEmpty() || proposer.roommatePreferences.size() <= pointer.get(proposer)){
                    //the map is empty! !!! 
                    //or check if the pointer is past the list? 
                    continue;
                }
                int point = pointer.get(proposer); 
                String receiverName = proposer.roommatePreferences.get(point); 
                UniversityStudent receiver = studentMap.get(receiverName); 
                pointer.put(proposer, pointer.get(proposer) + 1); //incrimate to the next pointer! 
                if(receiver == null){
                    //typo in the name!
                    unpairedQueue.add(proposer); 
                    continue;  
                }

                //proposal and decision logic. 
                if(receiver.getRoommate() == null){
                    //there is no roommate!!
                    //automatic YES! 
                    receiver.setRoommate(proposer); 
                    proposer.setRoommate(receiver);
                    //remove proposer from the queue! 
                    //if there is a better match then we will put this back on later! 
                }
                else{
                    //they do have a roomate
                        //iterate through each name that the receiver wants ! 
                        UniversityStudent currRoommate = receiver.getRoommate();                        int rankProposer = receiver.roommatePreferences.indexOf(proposer.getName()); 
                        int currRank = receiver.roommatePreferences.indexOf(currRoommate.getName()); 
                        if(rankProposer > currRank || rankProposer == -1){
                            //oh no they want the current one more!
                            //also means that they aren't on the list!  
                            //reject the proposal! 
                            unpairedQueue.add(proposer); //didnt work out! 
                        }
                        if(currRank > rankProposer){
                            //YAY they want each other! 
                            //accept proposal. 
                            currRoommate.setRoommate(null); //set the currentPartner's roomate to null! 
                            unpairedQueue.add(currRoommate);

                            receiver.setRoommate(proposer); 
                            proposer.setRoommate(receiver); //yay now they have eachother! 
                        } 
                        //i think this means that they are already on their list? 
                    
                }
                        
            }

                //receiever currently has a roommate selected! 

    }



//what happens if student has a preference but their preferred partners dont have them on their lists?
//does the preferred name in the proposer's list actually map to a universitystudent object? 



        //implements the GaleShipley logic
        //first initialize the core data studctures
        //second create the pre-processing with ranking map and initialize proposal pointers
        //third i need to do the algorithm loop
        //this runs as long as students free to propose
        //fourth i need to finalize the matches


            //heap so that we can prioroitize????
            //go through the prefererred roomates. if any match then they are prioritized in thr queue! 
            //A proposal is accepted if the receiver is unpaired or prefers the proposer over their current roommate.

        
        
    }

