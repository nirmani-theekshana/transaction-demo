// Location: src/main/java/com/example/transactiondemo/model/AcademicInfo.java
package backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "academic_info")
public class AcademicInfo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "student_id", nullable = false)
    private String studentId;

    @Column(nullable = false)
    private String school;

    @Column(nullable = false)
    private String stream;

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getStudentId() { return studentId; }
    public void setStudentId(String studentId) { this.studentId = studentId; }
    public String getSchool() { return school; }
    public void setSchool(String school) { this.school = school; }
    public String getStream() { return stream; }
    public void setStream(String stream) { this.stream = stream; }
}