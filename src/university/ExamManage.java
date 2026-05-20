package university;

public class ExamManage {


    private int[][] grades;
    private boolean[][] taken;

    public ExamManage(int maxStudents, int maxCourses) {
        grades = new int[maxStudents][maxCourses];
        taken = new boolean[maxStudents][maxCourses];
    }

    public void exam(int studentId, int courseCode, int grade) {
        int studentIndex = studentId - 10000;
        int courseIndex = courseCode - 10;

        grades[studentIndex][courseIndex] = grade;
        taken[studentIndex][courseIndex] = true;
    }

    public String studentAvg(int studentId) {
        int studentIndex = studentId - 10000;
        int sum = 0, count = 0;

        for (int courseIndex = 0; courseIndex < taken[0].length; courseIndex++) {
            if (taken[studentIndex][courseIndex]) {
                sum += grades[studentIndex][courseIndex];
                count++;
            }
        }

        if (count == 0)
            return "Student " + studentId + " hasn't taken any exams";

        double avg = (double) sum / count;
        return "Student " + studentId + " : " + String.format("%.1f", avg);
    }
    public double courseAverageValue(int courseCode) {
        int courseIndex = courseCode - 10;
        int sum = 0, count = 0;
        for (int studentIndex = 0; studentIndex < taken.length; studentIndex++) {
            if (taken[studentIndex][courseIndex]) {
                sum += grades[studentIndex][courseIndex];
                count++;
            }
        }
        if (count == 0){
            return Double.NaN;
        }

    return (double) sum / count;
}

    public String courseAvg(int courseCode) {
        int courseIndex = courseCode - 10;
        int sum = 0, count = 0;

        for (int studentIndex = 0; studentIndex < taken.length; studentIndex++) {
            if (taken[studentIndex][courseIndex]) {
                sum += grades[studentIndex][courseIndex];
                count++;
            }
        }

        if (count == 0)
            return "No student has taken the exam in " + courseCode;

        double avg = (double) sum / count;
        return "The average for the course " + courseCode + " is: " + String.format("%.1f", avg);
    }
    public boolean hasTakenExam(int StudentIndex,int courseIndex){
        return taken[StudentIndex][courseIndex];
    }
    public int getGrade(int studentIndex, int courseIndex) {
        return grades[studentIndex][courseIndex];
    }
}



