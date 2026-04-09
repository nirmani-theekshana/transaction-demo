// Location: src/main/java/com/example/transactiondemo/service/EnrollmentService.java
package backend.service;

import backend.dto.EnrollmentRequest;
import backend.model.Course;
import backend.model.Enrollment;
import backend.model.Student;
import backend.repository.CourseRepository;
import backend.repository.EnrollmentRepository;
import backend.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@Service
public class EnrollmentService {

    private final StudentRepository studentRepository;
    private final CourseRepository courseRepository;
    private final EnrollmentRepository enrollmentRepository;

    public EnrollmentService(StudentRepository studentRepository,
                             CourseRepository courseRepository,
                             EnrollmentRepository enrollmentRepository) {
        this.studentRepository = studentRepository;
        this.courseRepository = courseRepository;
        this.enrollmentRepository = enrollmentRepository;
    }

    @Transactional  // <-- This annotation is the key!
    // If ANY exception is thrown inside this method,
    // ALL database writes are automatically rolled back.
    public Map<String, Object> enrollStudent(EnrollmentRequest request) {

        // Step 1: Save student
        Student student = new Student();
        student.setName(request.getStudentName());
        student.setAge(request.getStudentAge());
        Student savedStudent = studentRepository.save(student);

        // Step 2: Save course
        Course course = new Course();
        course.setTitle(request.getCourseTitle());
        course.setCredits(request.getCourseCredits());
        Course savedCourse = courseRepository.save(course);

        // Step 3: Simulate a failure BEFORE saving enrollment
        // This proves that student and course records also get rolled back
        if (request.isSimulateFailure()) {
            throw new RuntimeException(
                "Simulated failure! Rolling back student and course inserts too."
            );
        }

        // Step 4: Save enrollment (links student and course)
        Enrollment enrollment = new Enrollment();
        enrollment.setStudentId(savedStudent.getId());
        enrollment.setCourseId(savedCourse.getId());
        enrollment.setEnrollmentDate(LocalDate.now());
        Enrollment savedEnrollment = enrollmentRepository.save(enrollment);

        Map<String, Object> result = new HashMap<>();
        result.put("student", savedStudent);
        result.put("course", savedCourse);
        result.put("enrollment", savedEnrollment);
        result.put("message", "All three records saved successfully!");
        return result;
    }

    public Map<String, Object> getAllData() {
        Map<String, Object> data = new HashMap<>();
        data.put("students", studentRepository.findAll());
        data.put("courses", courseRepository.findAll());
        data.put("enrollments", enrollmentRepository.findAll());
        return data;
    }
}