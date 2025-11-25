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
     * Executes the Gale-Shapley algorithm to find a stable pairing of roommates
     * among the given list of students. Students with preferences will attempt to propose.
     *
     * @param students The list of UniversityStudent objects to be matched.
     */
    public static void assignRoommates(List<UniversityStudent> students) {
        Map<String, UniversityStudent> studentMap; //names to university student 
        Map<String, UniversityStudent> matchedMap; //who they are currently matched with! 
        Map<UniversityStudent, Integer> pointer; //this keeps track of the index of the preferences for their proposal! 
        Queue<UniversityStudent> unpairedQueue; //these people have no pairs!
        Map<UniversityStudent, ArrayList<String>> compareMap; //map for comparing proposals

            //first initialize the core data studctures
            for(UniversityStudent student : students){
                //goes through each student to initialize structure 
                student.setRoommate(null); 
                studentMap.put(student.name, student); 
                if(!student.roommatePreferences.isEmpty()){
                    //these have a preference!!!
                    unpairedQueue.add(student); 
                    pointer.put(student, 0); //we want to start proposing at the 0th index. 
                    //make the map that goes in compareMap
                    ArrayList<String> rankings = new ArrayList<>(); 
                    for(int i = 0; i< student.roommatePreferences.size(); i++){
                        rankings.add(student.roommatePreferences.get(i)); //gets the name and the index of the list! 
                    }
                    compareMap.put(student, rankings); 
                }
            }

            while (!unpairedQueue.isEmpty()) {
                //loop until all of the people have proposed! 
                UniversityStudent proposer = unpairedQueue.poll(); //gets the top person in the queue! 
                if(compareMap.get(proposer) != null){
                    //the map is not empty! 
                    continue;
                }
                int point = pointer.get(proposer); 
                String receiverName = compareMap.get(proposer).get(point); 
                UniversityStudent receiver = studentMap.get(receiverName); 
                pointer.set(student, pointer.get(student) + 1); //incrimate to the next pointer! 

                //proposal and decision logic. 
                if(receiver.getRoommate() == null){
                    //there is no roommate!!
                    for(String names : compareMap.get(receiver)){
                        //iterate through each name that the receiver wants ! 
                        if(names.equals(proposer.getName())){
                            //YAY they want each other! 
                            //accept proposal. 
                            receiver.setRoommate(proposer); 
                            proposer.setRoommate(receiver); //yay now they have eachother! 
                        } else{
                        //nope! reject!!!
                        unpairedQueue.add(proposer); //didnt work out! 
                        }
                    }
                } else{
                    String partner = receiver.getRoommate().getName(); 
                    int partnerIndex = compareMap.get(receiver).getIndex(partner); //may need a map that says the index! 
                    for(String ranked : compareMap.get(receiver)){
                        //iterate through the index to see if proposer is on it! 
                        if(ranked.equals(proposer.getName())){
                            //get index! 
                            //compare index!!!
                            //now put set currentPartners roomate to null
                            //put the ex-partner (currentPartner) back into the unpaired students queue
                            //establish a new mutual match

                            //if less than then reject proposer
                            //put proposer back into unpaired students queue!!!
                            //exit!!
                            //do this outside of the if statement aswell! 
                        }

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
}
