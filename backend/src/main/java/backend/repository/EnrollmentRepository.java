// Location: src/main/java/com/example/transactiondemo/repository/EnrollmentRepository.java
package backend.repository;

import backend.model.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {}