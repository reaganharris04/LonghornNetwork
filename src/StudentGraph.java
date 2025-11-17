import java.util.*;

/**
 * Represents the Longhorn Network as a weighted, undirected graph.
 * Nodes are UniversityStudent objects, and edge weights are connection strengths.
 * This graph is used for both Pod Formation (Prim's) and Referral Path Finding (Dijkstra's).
 */
public class StudentGraph {
    //private field: Map<UniversityStudent, List<Edge>> adjacencyList;

    /**
     * Initializes the StudentGraph by creating nodes for all students and
     * adding weighted edges between all pairs based on their calculated connection strength.
     * Edges should only be added if the strength is greater than 0.
     *
     * @param students The list of all UniversityStudent objects to be included in the graph.
     */
    public StudentGraph(List<UniversityStudent> students) {
        //Initialize graph structure and build edges.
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
    public void addEdge(UniversityStudent u, UniversityStudent v, int weight) {
        // TODO: Implement logic to add the edge to the adjacency list.
    }

    /**
     * Retrieves all outgoing edges (neighbors) for a specified student node.
     *
     * @param s The student node whose neighbors are requested.
     * @return A List of Edge objects connected to student s.
     */
    public List<Edge> getNeighbors(UniversityStudent s) {
        // TODO: Return the list of edges from the adjacency structure.
        return new ArrayList<>();
    }

    /**
     * Retrieves all student nodes present in the graph.
     *
     * @return A Collection of all UniversityStudent nodes.
     */
    public Collection<UniversityStudent> getAllNodes() {
        // TODO: Return all keys (students) from the adjacency structure.
        return Collections.emptyList();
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
