import java.util.*;

/**
 * Finds the shortest path (strongest connection) to a student with a target internship
 * using Dijkstra's algorithm on the StudentGraph.
 */
public class ReferralPathFinder {
    private StudentGraph graph; 
    private static final int MAX_WEIGHT = 10; //change this to infinity! 

    /**
     * Constructs a ReferralPathFinder, initializing it with the student network graph.
     *
     * @param graph The StudentGraph representing the student network.
     */
    public ReferralPathFinder(StudentGraph graph) {
        // Constructor
        this.graph = graph; 
    }

/**
     * Uses a variation of Dijkstra's algorithm to find a path from a starting student
     * to any student who has interned at the target company.
     * The path prioritizes stronger connections by inverting the edge weights (cost = 10 - weight).
     *
     * @param start The starting student for the path search.
     * @param targetCompany The name of the company for which a referral is sought.
     * @return A List of UniversityStudent objects representing the path, or an empty list if no path is found.
     */
    public List<UniversityStudent> findReferralPath(UniversityStudent start, String targetCompany) {
        // TODO: Implement Dijkstra's algorithm logic with inverted weights.
        //maybe i can have it like the normal PQ with a name and a cost for one map. 

        //distance map for minimum accumulated cost from start to other students. 
        Map<UniversityStudent, Integer> cost = new HashMap<>(); 
        //predecessor map. store the student that immedietly predeces the current student on the shortest path
        Map<UniversityStudent, UniversityStudent> previous = new HashMap<>(); 
        //priorityqueue
        PriorityQueue<QueueNode> pq = new PriorityQueue<>(); 

        UniversityStudent targetNode = null; //this is the final referral student

        //list of the vistied nodes
        List<UniversityStudent> visited = new ArrayList<>(); 


        cost.put(start,0); 
        for(UniversityStudent student: graph.getAllNodes()){
            cost.put(student, MAX_WEIGHT); 
            previous.put(student, null); 
        }
        
        cost.put(start, 0); 
        
        pq.add(new QueueNode(start, 0)); 
        boolean found = false; 
        visited.add(start); 

        while(!pq.isEmpty()){
            QueueNode current = pq.poll(); 
            UniversityStudent currStudent = current.student; 
            int currCost = current.cost; 

            //skip if there is already a better way! 
            if(currCost > cost.get(currStudent)){
                continue; 
            }

            //yay the current student contains the target internship! 
            if(currStudent.previousInternships.contains(targetCompany)){
                targetNode = currStudent; 
                break; 
                //yay we found it! 
            }

            //loop through each edge! 
            for(StudentGraph.Edge edge : graph.getNeighbors(currStudent)){
                //edge cost! 
                int edgeCost = MAX_WEIGHT - edge.weight; 
                int newCost = currCost + edgeCost; 

                //check if this this shorter! 
                if(newCost < cost.get(edge.neighbor)){
                    //update the path. 
                    cost.put(edge.neighbor, newCost); 
                    previous.put(edge.neighbor, currStudent); 

                    //add the updates node to the priority queue
                    pq.add(new QueueNode(edge.neighbor, newCost)); 

                }
            }
        }

        //reconstruct the path to get the list! 
        if(targetNode ==null){
            //we did not find one! 
            return new ArrayList<>(); 
        }

        LinkedList<UniversityStudent> path = new LinkedList<>(); 
        UniversityStudent currentStudent = targetNode; 
        //loop through the previous 
        while(currentStudent != null){
            path.addFirst(currentStudent); //makes this the beginning in order to reverse
            if(currentStudent.equals(start)){
                break; 
            }
            currentStudent= previous.get(currentStudent); 
        }

        return path; 

        //loop to check through the edges! make a queue. have everything be infinity. if less than total of the value then this is a keep! 
        //if alread ychecked skip! 

        //stronger connections are "shortest" path! 

        //invert connection (10 - weight)

        //starting student begins the queue....

        //return path! this is the list of the university student! 

        //begin with A in the prirority queue! 
        //dequeue (A,0). mark A as visited.
        //current vertex is A. loop through A's edges. 
        //if sum of cost of A + edges is less than current cost of next node. update cost and prev.

        //A -> B = 0 + 1 < infinity.
        //all edges. [(B,1),(C,7),(G,17)]
        //now loop through B's edges. 
        //

        
    }

    /**
 * Inner class used by Dijkstra's algorithm to store a UniversityStudent
 * current minimum cost to reach that student from the start node.
 * implements Comparable to prioritize the node
 */
    private static class QueueNode implements Comparable<QueueNode> {
        public UniversityStudent student; 
        public int cost; 

        public QueueNode(UniversityStudent student, int cost){
            this.student = student; 
            this.cost = cost; 
        }

        //comparison based on cost
        @Override
        public int compareTo(QueueNode other){
            return Integer.compare(this.cost, other.cost); 
        }
    }




}
