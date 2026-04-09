// Location: src/main/java/com/example/transactiondemo/dto/EnrollmentRequest.java
package backend.dto;

public class EnrollmentRequest {

    private String studentName;
    private int studentAge;
    private String courseTitle;
    private int courseCredits;
    private boolean simulateFailure; // toggle this to test rollback

    // Getters and setters
    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }

    public int getStudentAge() { return studentAge; }
    public void setStudentAge(int studentAge) { this.studentAge = studentAge; }

    public String getCourseTitle() { return courseTitle; }
    public void setCourseTitle(String courseTitle) { this.courseTitle = courseTitle; }

    public int getCourseCredits() { return courseCredits; }
    public void setCourseCredits(int courseCredits) { this.courseCredits = courseCredits; }

    public boolean isSimulateFailure() { return simulateFailure; }
    public void setSimulateFailure(boolean simulateFailure) { this.simulateFailure = simulateFailure; }
}