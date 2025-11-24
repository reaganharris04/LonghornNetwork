import java.util.*;

/**
 * Represents the Longhorn Network as a weighted, undirected graph.
 * Nodes are UniversityStudent objects, and edge weights are connection strengths.
 * This graph is used for both Pod Formation (Prim's) and Referral Path Finding (Dijkstra's).
 */
public class StudentGraph {
    private Map<UniversityStudent, List<Edge>> adjacencyList; //main data structure ! 

    /**
     * Initializes the StudentGraph by creating nodes for all students and
     * adding weighted edges between all pairs based on their calculated connection strength.
     * Edges should only be added if the strength is greater than 0.
     *
     * @param students The list of all UniversityStudent objects to be included in the graph.
     */
    public StudentGraph(List<UniversityStudent> students) {
        this.adjacencyList = new HashMap<>();

        //add all students to the empty map! 
        for (UniversityStudent student : students){
            adjacencyList.put(student, new ArrayList<>()); //makes a list for each student! 
        }
        //Initialize graph structure and build edges.
        for(int i =0; i< students.size(); i++ ){
            for(int j = i+1; j < students.size(); j++){//skip duplicates
                int weight = students.get(i).calculateConnectionStrength(students.get(j));
                if(weight > 0){
                    //add edge. idk how to do this....
                    addEdge(students.get(i), students.get(j), weight); 
                }
            }
        }
    }

    /**
     * Adds a weighted, undirected edge between two students.
     * This method ensures the edge is added in both directions (u to v and v to u)
     * with the same weight.
     *
     * @param u The first student node.
     * @param v The second student node.
     * @param weight The connection strength between u and v.
     */
    public void addEdge(UniversityStudent first, UniversityStudent second, int weight) {
        //adds edges to both sides! 
        List<Edge> firstNeighbors = adjacencyList.get(first); 
        if(firstNeighbors != null){
            firstNeighbors.add(new Edge(second, weight));
        }

        List<Edge> secondNeighbors = adjacencyList.get(second); 
        if(secondNeighbors != null){
            secondNeighbors.add(new Edge(first, weight));
        }

    }

    /**
     * Retrieves all outgoing edges (neighbors) for a specified student node.
     *
     * @param s The student node whose neighbors are requested.
     * @return A List of Edge objects connected to student s.
     */
    public List<Edge> getNeighbors(UniversityStudent s) {
        // TODO: Return the list of edges from the adjacency structure.
        //adjacencyList.get(s); does this return the list of edges??
        List<Edge> neighbors = adjacencyList.get(s);
        if(neighbors == null){
            //this means that student is not on the graph! 
            return Collections.emptyList(); 
        }
        return neighbors;
    }

    /**
     * Retrieves all student nodes present in the graph.
     *
     * @return A Collection of all UniversityStudent nodes.
     */
    public Collection<UniversityStudent> getAllNodes() {
        //Return all keys (students) from the adjacency structure.
        return adjacencyList.keySet();
    }

    /**
     * Represents a weighted edge connection between two students in the graph.
     * This is a static inner class of StudentGraph.
     */
    public static class Edge {
        /** The neighboring student node. */
        public UniversityStudent neighbor;
        /** The weight of the connection (the connection strength). */
        public int weight;

        /**
         * Constructs an Edge.
         * @param neighbor The destination student.
         * @param weight The connection strength between the two students.
         */
        public Edge(UniversityStudent neighbor, int weight) {
            this.neighbor = neighbor;
            this.weight = weight;
        }
    }

}
