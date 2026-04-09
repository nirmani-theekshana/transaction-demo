// Location: src/main/java/com/example/transactiondemo/model/SubjectSelection.java
package backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "subject_selection")
public class SubjectSelection {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "student_id", nullable = false)
    private String studentId;

    @Column(nullable = false)
    private String subject1;

    @Column(nullable = false)
    private String subject2;

    @Column(nullable = false)
    private String subject3;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public String getSubject1() { return subject1; }
    public void setSubject1(String subject1) { this.subject1 = subject1; }
    public String getSubject2() { return subject2; }
    public void setSubject2(String subject2) { this.subject2 = subject2; }
    public String getSubject3() { return subject3; }
    public void setSubject3(String subject3) { this.subject3 = subject3; }
}