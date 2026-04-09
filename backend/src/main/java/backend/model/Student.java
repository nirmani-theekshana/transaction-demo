// Location: src/main/java/com/example/transactiondemo/model/Student.java
package backend.model;

import jakarta.persistence.*;

@Entity
@Table(name = "student")
public class Student {

    @Id
    @Column(name = "student_id")
    private String studentId;

    @Column(nullable = false, unique = true)
    private String name;

    @Column(nullable = false)
    private String school;

    @Column(nullable = false)
    private int age;

    @Column(nullable = false)
    private String telephone;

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
}