import java.util.*;


/**
 * Represents a generic student with fundamental attributes like name, major, and preferences.
 * This class serves as the base for more specific student types, such as UniversityStudent.
 */
public abstract class Student {
    protected String name;
    protected int age;
    protected String gender;
    protected int year;
    protected String major;
    protected double gpa;
    protected List<String> roommatePreferences;
    protected List<String> previousInternships;




    //not required but added
/**
     * Returns the unique identifier for this student.
     * @return the student id as a String
     */
    public abstract String getId();

    /**
     * Returns the student's display name.
     * @return student's name
     */
    public abstract String getName();

/**
     * Calculates the connection strength between this student and another student.
     * This is a key metric used in graph formation and pathfinding algorithms.
     * The connection strength is based on factors like shared major, age, internships, and roommate status.
     *
     * @param other The other student to calculate the connection strength with.
     * @return The calculated connection strength as an integer. Higher value means stronger connection.
     */
    public abstract int calculateConnectionStrength(Student other);
}
