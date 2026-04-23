// Location: src/main/java/com/example/transactiondemo/dto/EnrollmentRequest.java
package backend.dto;

public class EnrollmentRequest {
    private String studentId;
    private String name;
    private String school;
    private int age;
    private String telephone;
    private String stream;
    private String subject1;
    private String subject2;
    private String subject3;

    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getSchool() { return school; }
    public void setSchool(String school) { this.school = school; }
    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }
    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    public String getStream() { return stream; }
    public void setStream(String stream) { this.stream = stream; }
    public String getSubject1() { return subject1; }
    public void setSubject1(String subject1) { this.subject1 = subject1; }
    public String getSubject2() { return subject2; }
    public void setSubject2(String subject2) { this.subject2 = subject2; }
    public String getSubject3() { return subject3; }
    public void setSubject3(String subject3) { this.subject3 = subject3; }
}