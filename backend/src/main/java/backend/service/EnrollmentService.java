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
import java.util.List;
import java.util.Map;

@Service
public class EnrollmentService {

    private final StudentRepository studentRepository;
    private final AcademicInfoRepository academicInfoRepository;
    private final SubjectSelectionRepository subjectSelectionRepository;
    private final LockCheckService lockCheckService;

    public EnrollmentService(StudentRepository studentRepository,
                             AcademicInfoRepository academicInfoRepository,
                             SubjectSelectionRepository subjectSelectionRepository,
                             LockCheckService lockCheckService) {
        this.studentRepository = studentRepository;
        this.academicInfoRepository = academicInfoRepository;
        this.subjectSelectionRepository = subjectSelectionRepository;
        this.lockCheckService = lockCheckService;
    }

    @Transactional
    public Map<String, Object> enrollStudent(EnrollmentRequest request) {

        // Check for duplicate name
        if (studentRepository.existsByName(request.getName())) {
            throw new IllegalArgumentException(
                "A student with the name \"" + request.getName() + "\" already exists."
            );
        }

        try {
            // Table 1: student
            Student student = new Student();
            student.setStudentId(request.getStudentId());
            student.setName(request.getName());
            student.setSchool(request.getSchool());
            student.setAge(request.getAge());
            student.setTelephone(request.getTelephone());
            studentRepository.saveAndFlush(student);

            // Table 2: academic_info
            AcademicInfo academic = new AcademicInfo();
            academic.setStudentId(request.getStudentId());
            academic.setSchool(request.getSchool());
            academic.setStream(request.getStream());
            academicInfoRepository.saveAndFlush(academic);

            // Table 3: subject_selection
            SubjectSelection subjects = new SubjectSelection();
            subjects.setStudentId(request.getStudentId());
            subjects.setSubject1(request.getSubject1());
            subjects.setSubject2(request.getSubject2());
            subjects.setSubject3(request.getSubject3());
            subjectSelectionRepository.saveAndFlush(subjects);

            Map<String, Object> result = new HashMap<>();
            result.put("message", "Student registered successfully!");
            return result;

        } catch (Exception e) {
            // Check if the cause is a table lock
            List<String> lockedTables = lockCheckService.getLockedTables();
            String lockMessage = lockCheckService.buildLockMessage(lockedTables);

            if (lockMessage != null) {
                // A lock was detected — throw specific exception
                throw new TableLockedException(lockMessage, lockedTables);
            }

            // Not a lock issue — rethrow original
            throw e;
        }
    }

    public Map<String, Object> getAllData() {
        Map<String, Object> data = new HashMap<>();
        data.put("students", studentRepository.findAll());
        data.put("academicInfo", academicInfoRepository.findAll());
        data.put("subjectSelections", subjectSelectionRepository.findAll());
        return data;
    }
}