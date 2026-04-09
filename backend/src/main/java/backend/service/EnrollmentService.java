// Location: src/main/java/com/example/transactiondemo/service/EnrollmentService.java
package backend.service;

import backend.dto.EnrollmentRequest;
import backend.model.AcademicInfo;
import backend.model.Student;
import backend.model.SubjectSelection;
import backend.repository.AcademicInfoRepository;
import backend.repository.StudentRepository;
import backend.repository.SubjectSelectionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

@Service
public class EnrollmentService {

    private final StudentRepository studentRepository;
    private final AcademicInfoRepository academicInfoRepository;
    private final SubjectSelectionRepository subjectSelectionRepository;

    public EnrollmentService(StudentRepository studentRepository,
                             AcademicInfoRepository academicInfoRepository,
                             SubjectSelectionRepository subjectSelectionRepository) {
        this.studentRepository = studentRepository;
        this.academicInfoRepository = academicInfoRepository;
        this.subjectSelectionRepository = subjectSelectionRepository;
    }

    @Transactional
    public Map<String, Object> enrollStudent(EnrollmentRequest request) {

        if (studentRepository.existsByName(request.getName())) {
            throw new IllegalArgumentException(
                "A student with the name \"" + request.getName() + "\" already exists."
            );
        }

        Student student = new Student();
        student.setStudentId(request.getStudentId());
        student.setName(request.getName());
        student.setSchool(request.getSchool());
        student.setAge(request.getAge());
        student.setTelephone(request.getTelephone());
        studentRepository.save(student);

        AcademicInfo academic = new AcademicInfo();
        academic.setStudentId(request.getStudentId());
        academic.setSchool(request.getSchool());
        academic.setStream(request.getStream());
        academicInfoRepository.save(academic);

        SubjectSelection subjects = new SubjectSelection();
        subjects.setStudentId(request.getStudentId());
        subjects.setSubject1(request.getSubject1());
        subjects.setSubject2(request.getSubject2());
        subjects.setSubject3(request.getSubject3());
        subjectSelectionRepository.save(subjects);

        Map<String, Object> result = new HashMap<>();
        result.put("message", "Student registered successfully!");
        return result;
    }

    public Map<String, Object> getAllData() {
        Map<String, Object> data = new HashMap<>();
        data.put("students", studentRepository.findAll());
        data.put("academicInfo", academicInfoRepository.findAll());
        data.put("subjectSelections", subjectSelectionRepository.findAll());
        return data;
    }
}