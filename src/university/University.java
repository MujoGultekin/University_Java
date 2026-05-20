package university;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

/**
 * This class represents a university education system.
 * 
 * It manages students and courses.
 *
 */
public class University {
	private String name;
    private String rectorFirstName;
    private String rectorLastName;

// R1
	/**
	 * Constructor
	 * @param name name of the university
	 */
	public University(String name){
		this.name = name;
		// Example of logging
		// logger.info("Creating extended university object");
		//TODO: to be implemented
	}
	
	/**
	 * Getter for the name of the university
	 * 
	 * @return name of university
	 */
	public String getName(){
		//TODO: to be implemented
		//return null;
		return name;
	}
	
	/**
	 * Defines the rector for the university
	 * 
	 * @param first first name of the rector
	 * @param last	last name of the rector
	 */
	public void setRector(String first, String last){
		//TODO: to be implemented
		this.rectorFirstName = first;
		this.rectorLastName = last;
	}
	
	/**
	 * Retrieves the rector of the university with the format "First Last"
	 * 
	 * @return name of the rector
	 */
	public String getRector(){
		//TODO: to be implemented
		//return null;
		if (rectorFirstName != null && rectorLastName != null) {
            return rectorFirstName + " " + rectorLastName;
        } else {
            return null; // Or throw exception / return empty string, depending on design
        }
	}
	
// R2

	private static final int MAX_STUDENTS = 1000;
    private static final int START_ID = 10000;

    private String[] firstNames = new String[MAX_STUDENTS];
    private String[] lastNames = new String[MAX_STUDENTS];
    private int studentCount = 0;

	/**
	 * Enrol a student in the university
	 * The university assigns ID numbers 
	 * progressively from number 10000.
	 * 
	 * @param first first name of the student
	 * @param last last name of the student
	 * 
	 * @return unique ID of the newly enrolled student
	 */
	
        
	public int enroll(String first, String last){
		//TODO: to be implemented
		if (studentCount >= MAX_STUDENTS) {
            throw new IllegalStateException("Maximum number of students reached.");
        }
        firstNames[studentCount] = first;
        lastNames[studentCount] = last;
        int assignedId = START_ID + studentCount;
        studentCount++;
		logger.info("New student enrolled: " + assignedId + ", " + first + " " + last);
        return assignedId;
		
    }
		
	
	/**
	 * Retrieves the information for a given student.
	 * The university assigns IDs progressively starting from 10000
	 * 
	 * @param id the ID of the student
	 * 
	 * @return information about the student
	 */
	public String student(int id){
		//TODO: to be implemented
		int index = id - START_ID;
        if (index < 0 || index >= studentCount) {
            return "Student not found";
        }
        return id + " " + firstNames[index] + " " + lastNames[index];
	}
	
// R3

	private static final int MAX_COURSES = 50; 
	private static final int MAX_COURSE_ATTENDEES = 100;
    private static final int MAX_COURSES_PER_STUDENT = 25; 

    private String[] courseTitles = new String[MAX_COURSES];
    private String[] courseTeachers = new String[MAX_COURSES];

    private int nextCourseCode = 10; 
    private int courseCount = 0; 

	private int[][] courseAttendees = new int[MAX_COURSES][MAX_COURSE_ATTENDEES];
    private int[] courseEnrollmentCount = new int[MAX_COURSES];

    private int[][] studentCourses = new int[MAX_STUDENTS][MAX_COURSES_PER_STUDENT]; 
    private int[] studentCourseCount = new int[MAX_STUDENTS]; 

	private ExamManage examManagement = new ExamManage(MAX_STUDENTS, MAX_COURSES);

	/**
	 * Activates a new course with the given teacher
	 * Course codes are assigned progressively starting from 10.
	 * 
	 * @param title title of the course
	 * @param teacher name of the teacher
	 * 
	 * @return the unique code assigned to the course
	 */
	public int activate(String title, String teacher){
		//TODO: to be implemented
		if (courseCount >= MAX_COURSES) {
            throw new IllegalStateException("Maximum number of courses reached.");
        }
        courseTitles[courseCount] = title;
        courseTeachers[courseCount] = teacher;
        int courseCode = nextCourseCode;
        courseCount++;
        nextCourseCode++; 
        logger.info("Course activated: " + courseCode + " " + title + " by " + teacher); 
        return courseCode;
	}
	
	/**
	 * Retrieve the information for a given course.
	 * 
	 * The course information is formatted as a string containing 
	 * code, title, and teacher separated by commas, 
	 * e.g., {@code "10,Object Oriented Programming,James Gosling"}.
	 * 
	 * @param code unique code of the course
	 * 
	 * @return information about the course
	 */
	public String course(int code){
		//TODO: to be implemented
		if (code >= 10 && code < nextCourseCode) {
            int index = code - 10;
            return code + "," + courseTitles[index] + "," + courseTeachers[index];
        } else {
            return "Course not found";
        }
	}
	
// R4
	/**
	 * Register a student to attend a course
	 * @param studentID id of the student
	 * @param courseCode id of the course
	 */
	public void register(int studentID, int courseCode){
		//TODO: to be implemented
		int studentIndex = studentID - START_ID;
        int courseIndex = courseCode - 10;

        // Ensure the student is not attending more than 25 courses
        if (studentCourseCount[studentIndex] >= MAX_COURSES_PER_STUDENT) {
            throw new IllegalStateException("Student cannot attend more than 25 courses.");
        }

        // Ensure the course is not full
        if (courseEnrollmentCount[courseIndex] >= MAX_COURSE_ATTENDEES) {
            throw new IllegalStateException("Course is already full.");
        }

        // Register the student for the course
        studentCourses[studentIndex][studentCourseCount[studentIndex]] = courseCode;
        studentCourseCount[studentIndex]++;

        // Add the student to the course's attendees
        courseAttendees[courseIndex][courseEnrollmentCount[courseIndex]] = studentID;
        courseEnrollmentCount[courseIndex]++;

        logger.info("Student " + studentID + " registered for course " + courseCode);
	}
	
	/**
	 * Retrieve a list of attendees.
	 * 
	 * The students appear one per row (rows end with `'\n'`) 
	 * and each row is formatted as describe in in method {@link #student}
	 * 
	 * @param courseCode unique id of the course
	 * @return list of attendees separated by "\n"
	 */
	public String listAttendees(int courseCode){
		//TODO: to be implemented
		int courseIndex = courseCode - 10;
        StringBuilder attendees = new StringBuilder();

        for (int i = 0; i < courseEnrollmentCount[courseIndex]; i++) {
            int studentId = courseAttendees[courseIndex][i];
            int studentIndex = studentId - START_ID;
            attendees.append(studentId).append(" ").append(firstNames[studentIndex]).append(" ").append(lastNames[studentIndex]).append("\n");
        }

        return attendees.toString();
	}

	/**
	 * Retrieves the study plan for a student.
	 * 
	 * The study plan is reported as a string having
	 * one course per line (i.e. separated by '\n').
	 * The courses are formatted as describe in method {@link #course}
	 * 
	 * @param studentID id of the student
	 * 
	 * @return the list of courses the student is registered for
	 */
	public String studyPlan(int studentID){
		//TODO: to be implemented
		int studentIndex = studentID - START_ID;
        StringBuilder studyPlan = new StringBuilder();

        for (int i = 0; i < studentCourseCount[studentIndex]; i++) {
            int courseCode = studentCourses[studentIndex][i];
            int courseIndex = courseCode - 10;
            studyPlan.append(courseCode).append(",").append(courseTitles[courseIndex]).append(",").append(courseTeachers[courseIndex]).append("\n");
        }

        return studyPlan.toString();
	}

// R5
	/**
	 * records the grade (integer 0-30) for an exam can 
	 * 
	 * @param studentId the ID of the student
	 * @param courseID	course code 
	 * @param grade		grade ( 0-30)
	 */
	public void exam(int studentId, int courseID, int grade) {
		examManagement.exam(studentId, courseID, grade);
		logger.info("Student " + studentId + " took an exam in course " + courseID + " with grade " + grade);
	}

	/**
	 * Computes the average grade for a student and formats it as a string
	 * using the following format 
	 * 
	 * {@code "Student STUDENT_ID : AVG_GRADE"}. 
	 * 
	 * If the student has no exam recorded the method
	 * returns {@code "Student STUDENT_ID hasn't taken any exams"}.
	 * 
	 * @param studentId the ID of the student
	 * @return the average grade formatted as a string.
	 */
	public String studentAvg(int studentId) {
		return examManagement.studentAvg(studentId);
	}
	
	/**
	 * Computes the average grades of all students that took the exam for a given course.
	 * 
	 * The format is the following: 
	 * {@code "The average for the course COURSE_TITLE is: COURSE_AVG"}.
	 * 
	 * If no student took the exam for that course it returns {@code "No student has taken the exam in COURSE_TITLE"}.
	 * 
	 * @param courseId	course code 
	 * @return the course average formatted as a string
	 */
	public String courseAvg(int courseId) {
		int courseIndex = courseId - 10;
		String courseTitle = (courseIndex >= 0 && courseIndex < courseCount) ? courseTitles[courseIndex] : null;
		String avgString = examManagement.courseAvg(courseId);
		if (courseTitle == null) {
			return avgString; 
		}
		double avg = examManagement.courseAverageValue(courseId);
		if (Double.isNaN(avg)) {
			return "No student has taken the exam in " + courseTitle;
		} else {
			return "The average for the course " + courseTitle + " is: " + String.format("%.1f", avg);
		}
	}
	

// R6
    private class StudentPerformance {
		int index;
		double score;

    	public StudentPerformance(int index, double score) {
        	this.index = index;
        	this.score = score;
    	}
	}
	/**
	 * Retrieve information for the best students to award a price.
	 * 
	 * The students' score is evaluated as the average grade of the exams they've taken. 
	 * To take into account the number of exams taken and not only the grades, 
	 * a special bonus is assigned on top of the average grade: 
	 * the number of taken exams divided by the number of courses the student is enrolled to, multiplied by 10.
	 * The bonus is added to the exam average to compute the student score.
	 * 
	 * The method returns a string with the information about the three students with the highest score. 
	 * The students appear one per row (rows are terminated by a new-line character {@code '\n'}) 
	 * and each one of them is formatted as: {@code "STUDENT_FIRSTNAME STUDENT_LASTNAME : SCORE"}.
	 * 
	 * @return info on the best three students.
	 */
	public String topThreeStudents() {
		List<StudentPerformance> performanceList = new ArrayList<>();

    	for (int i = 0; i < studentCount; i++) {
        	int numCourses = studentCourseCount[i];
        	int numExams = 0;
        	int totalGrades = 0;

        	for (int j = 0; j < courseCount; j++) {
            	if (examManagement.hasTakenExam(i, j)) {
                	numExams++;
                	totalGrades += examManagement.getGrade(i, j);
            	}
        	}

        	if (numExams > 0 && numCourses > 0) {
            	double avgGrade = (double) totalGrades / numExams;
            	double bonus = ((double) numExams / numCourses) * 10.0;
            	double finalScore = avgGrade + bonus;
            	performanceList.add(new StudentPerformance(i, finalScore));
        	}
    	}

    	performanceList.sort((a, b) -> Double.compare(b.score, a.score)); // descending

    	StringBuilder result = new StringBuilder();
    	for (int k = 0; k < Math.min(3, performanceList.size()); k++) {
        	StudentPerformance sp = performanceList.get(k);
        	result.append(firstNames[sp.index])
			.append(" ")
            .append(lastNames[sp.index])
            .append(" : ")
            .append(String.format("%.1f", sp.score))
            .append("\n");
    	}

    	return result.toString();
}

// R7
    /**
     * This field points to the logger for the class that can be used
     * throughout the methods to log the activities.
     */
    public static final Logger logger = Logger.getLogger("University");

}


