import java.util.*;

/**
 * Finds the shortest path (strongest connection) to a student with a target internship
 * using Dijkstra's algorithm on the StudentGraph.
 */
public class ReferralPathFinder {
    private StudentGraph graph; 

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
        return new ArrayList<>();
    }
}
