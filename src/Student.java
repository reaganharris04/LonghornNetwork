import java.util.*;


/**
 * Represents a generic student with fundamental attributes like name, major, and preferences.
 * This class serves as the base for more specific student types, such as UniversityStudent.
 */
public abstract class Student {
    /** student's name. */
    protected String name;
    /** student's age */
    protected int age;
    /** student's gender */
    protected String gender;
    /** student's year */
    protected int year;
    /** student's major */
    protected String major;
    /** student's gpa*/
    protected double gpa;
    /** student's roommate preferences. */
    protected List<String> roommatePreferences;
    /** student's previous internships*/
    protected List<String> previousInternships;


    Student(UniversityStudent univStudent){
        name = univStudent.name;
        //continue more
    }

        /**
     * Creates a Student from raw attributes.
     *
     * @param name student's full name
     * @param age student's age
     * @param gender student's gender
     * @param year student's age
     * @param major student's major
     * @param gpa student's GPA
     * @param roommatePreferences ordered list of roommate ids the student prefers (may be empty)
     * @param previousInternships list of company names the student has interned at (may be empty)
     */
    Student(String name, int age, String gender, int year, String major, double gpa, List<String> roommatePreferences, List<String> previousInternships){
        this.name = name;
        this.age = age; 
        this.gender = gender; 
        this.year = year; 
        this.major = major;
        this.gpa = gpa;
        if(roommatePreferences != null){this.roommatePreferences = roommatePreferences; }
            else{Collections.emptyList();}
        if(previousInternships != null){this.previousInternships = previousInternships; }
            else{Collections.emptyList();}
    }

    //not required but added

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
